package com.example.planet.controller.user;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.SessionAttribute;

import com.example.planet.entity.Users;
import com.example.planet.service.user.FavoritesService;

import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
public class FavoritesController {

    private final FavoritesService favoritesService;

    /**
     * 詳細画面からお気に入り登録/解除（トグル）
     * JSONを返してJSで表示切替
     */
    @PostMapping("/user/favorites/toggle")
    @ResponseBody
    public ToggleFavoriteResponse toggleFavorite(
            @SessionAttribute("user") Users user,
            @RequestParam Integer applicationNo) {

        boolean isNowFavorite = favoritesService.toggleFavorite(user.getUserId(), applicationNo);

        return new ToggleFavoriteResponse(true, isNowFavorite);
    }

    // JSONレスポンス用DTO
    public record ToggleFavoriteResponse(boolean success, boolean isFavorite) {}
}
