package com.example.planet.controller.user;

import jakarta.servlet.http.HttpSession;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.example.planet.entity.Users;

@Controller
public class TopController {

    /**
     * TOP画面表示（初回アクセス時ポップアップ表示）
     */
    @GetMapping({"/", "/top"})
    public String showTop(HttpSession session, Model model) {

        // 初回アクセスかどうかを判定する
        Boolean visited = (Boolean) session.getAttribute("visitedTop");
        if (visited == null || !visited) {
            model.addAttribute("showPopup", true);
            session.setAttribute("visitedTop", true); // 2回目以降は表示しない
        } else {
            model.addAttribute("showPopup", false);
        }

        // ログイン済みユーザー取得（Sessionを想定）
        Users user = (Users) session.getAttribute("loggedInUser");
        model.addAttribute("user", user);

        return "user/top";
    }
}
