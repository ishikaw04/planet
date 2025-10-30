package com.example.planet.repository.user;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.planet.entity.Users;

@Repository
public interface RegisterRepository extends JpaRepository<Users, Integer> {

    // ユーザー名が既に存在するかチェック
    boolean existsByUsername(String username);
}
