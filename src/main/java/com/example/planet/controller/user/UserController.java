package com.example.planet.controller.user;

import java.util.Map;
import java.util.Optional;

import jakarta.servlet.http.HttpSession;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.example.planet.entity.Users;
import com.example.planet.service.user.UsersService;

import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
@RequestMapping("/user")
public class UserController {

    private final UsersService usersService;

    // ログインAPI（AJAX用）
    @PostMapping(value = "/user/login", consumes = "application/json", produces = "application/json")
    @ResponseBody
    public Map<String, Object> login(@RequestBody Map<String, String> request,
                                     HttpSession session) {

        String username = request.get("username");
        String password = request.get("password");

        Optional<Users> userOpt = usersService.authenticate(username, password);

        if (userOpt.isPresent()) {
            session.setAttribute("loggedInUser", userOpt.get());
            return Map.of("success", true, "message", "ログイン成功");
        } else {
            return Map.of("success", false, "message", "ユーザー名またはパスワードが違います");
        }
    }

    // トップページ表示
    @GetMapping("/top")
    public String topPage() {
        return "user/top";
    }
}