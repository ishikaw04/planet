package com.example.planet.service.user;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.planet.entity.Favorites;
import com.example.planet.repository.user.FavoritesRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class FavoritesService {

    private final FavoritesRepository favoritesRepository;

    /**
     * お気に入りをトグルする（登録 → 解除、解除 → 登録）。
     * トグル後の状態（true=登録済み、false=未登録）を返す。
     */
    @Transactional
    public boolean toggleFavorite(Integer userId, Integer applicationNo) {
        return favoritesRepository.findByUserIdAndApplicationNo(userId, applicationNo)
            .map(favorite -> {
                // 登録済み → 削除して false を返す
                favoritesRepository.delete(favorite);
                return false;
            })
            .orElseGet(() -> {
                // 未登録 → 新規登録して true を返す
                Favorites fav = new Favorites();
                fav.setUserId(userId);
                fav.setApplicationNo(applicationNo);
                favoritesRepository.save(fav);
                return true;
            });
    }
}
