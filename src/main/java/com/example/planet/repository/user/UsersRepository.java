package com.example.planet.repository.user;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.planet.entity.Users;

@Repository
public interface UsersRepository extends JpaRepository<Users, Integer> {

    // Optional<Users> を返すように変更
    Optional<Users> findByUsernameAndPassword(String username, String password);
 // 追加
    boolean existsByUsername(String username);
}
