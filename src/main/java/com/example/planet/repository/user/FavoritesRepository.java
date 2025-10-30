package com.example.planet.repository.user;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.planet.entity.Favorites;
import com.example.planet.entity.FavoritesId;

@Repository
public interface FavoritesRepository extends JpaRepository<Favorites, FavoritesId> {

    Optional<Favorites> findByUserIdAndApplicationNo(Integer userId, Integer applicationNo);
    
    boolean existsByUserIdAndApplicationNo(Integer userId, Integer applicationNo);
}