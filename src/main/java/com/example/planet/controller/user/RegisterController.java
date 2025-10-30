package com.example.planet.controller.user;

import jakarta.servlet.http.HttpSession;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.planet.dto.RegisterForm;
import com.example.planet.entity.Users;
import com.example.planet.service.user.RegisterService;

import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
public class RegisterController {

    private final RegisterService registerService;

    /** 新規登録画面表示 */
    @GetMapping("/user/register")
    public String showRegisterForm(Model model) {
        // 空のフォームオブジェクトを Model にセット
        model.addAttribute("registerForm", new RegisterForm());
        return "user/register";
    }

    /** 新規登録処理 */
    @PostMapping("/user/register")
    public String registerUser(@ModelAttribute RegisterForm registerForm,
                               Model model,
                               HttpSession session) {

        // 登録済みユーザー名チェック
        if (registerService.existsByUsername(registerForm.getUsername())) {
            // 入力済み値を保持したフォームオブジェクトを返す
            model.addAttribute("registerForm", registerForm);
            model.addAttribute("errorUserName", "このユーザー名は既に使用されています。");
            return "user/register";
        }

        // 新規登録
        Users user = registerService.register(registerForm.getUsername(), registerForm.getPassword());

        // 登録後にログイン状態を保持
        session.setAttribute("loggedInUser", user);

        // 完了画面に表示する情報
        model.addAttribute("registeredUserName", user.getUsername());
        model.addAttribute("registeredPassword", registerForm.getPassword());

        return "user/register_complete";
    }

    /** 登録せずにTOPに進む */
    @PostMapping("/user/register/skip")
    public String skipRegister(HttpSession session) {
        session.removeAttribute("loggedInUser"); // 未ログイン状態
        return "redirect:/top";
    }
}
