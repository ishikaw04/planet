package com.example.planet.controller.user;

import jakarta.servlet.http.HttpSession;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.example.planet.dto.VarietyDetail;
import com.example.planet.service.user.VarietyService;

import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
public class VarietyController {

    private final VarietyService varietyService;

    @GetMapping("/variety/{applicationNo}")
    public String detail(@PathVariable Integer applicationNo, Model model, HttpSession session) {
        Integer userId = (Integer) session.getAttribute("userId");

        // Optional安全取得
        VarietyDetail detail = varietyService.getDetail(applicationNo, userId).orElse(null);

        if (detail == null) {
            model.addAttribute("error", "該当の品種は存在しません。");
            model.addAttribute("results", null); // ← search_result.html用に追加
            return "user/search_result";
        }

        model.addAttribute("detail", detail);
        model.addAttribute("isFavorite", detail.isFavorite()); // ← テンプレートで使うならこれも
        return "user/variety_detail";
    }
}