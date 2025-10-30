package com.example.planet.controller.user;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.SessionAttribute;

import com.example.planet.entity.Inquiries;
import com.example.planet.entity.Users;
import com.example.planet.service.user.InquiriesService;

import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
@RequestMapping("/inquiries")
public class InquiriesController {

    private final InquiriesService inquiriesService;

    /**
     * お問い合わせフォーム表示
     */
    @GetMapping
    public String showForm(@SessionAttribute(name = "user", required = false) Users user, Model model) {
        model.addAttribute("inquiry", new Inquiries());
        model.addAttribute("username", user != null ? user.getUsername() : "");
        return "user/inquiries_form";
    }

    /**
     * お問い合わせ確認画面表示
     */
    @PostMapping("/confirm")
    public String confirmInquiry(
            @ModelAttribute Inquiries inquiry,
            @SessionAttribute("user") Users user,
            Model model) {

        // ログイン中のユーザーID・ユーザー名を設定
        inquiry.setUserId(user.getUserId());
        model.addAttribute("inquiry", inquiry);
        model.addAttribute("username", user.getUsername());

        return "user/inquiries_confirm";
    }

    /**
     * お問い合わせ送信処理
     */
    @PostMapping("/send")
    public String sendInquiry(
            @ModelAttribute Inquiries inquiry,
            @SessionAttribute("user") Users user,
            Model model) {

        // DBに保存
        inquiriesService.sendInquiry(user.getUserId(), inquiry.getSubject(), inquiry.getMessage());

        // 送信完了メッセージを表示する場合はモデルに追加可能
        model.addAttribute("message", "お問い合わせ内容を送信しました。");

        // TOP画面にリダイレクト
        return "redirect:/top";
    }
}
