package com.example.planet.service.user;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.planet.entity.Users;
import com.example.planet.repository.user.UsersRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class RegisterService {

    private final UsersRepository usersRepository;

    /** ユーザー名が存在するか確認 */
    public boolean existsByUsername(String username) {
        return usersRepository.existsByUsername(username);
    }

    /** 新規ユーザー登録 */
    @Transactional
    public Users register(String username, String password) {
        Users user = new Users();
        user.setUsername(username);
        user.setPassword(password);
        return usersRepository.save(user);
    }
}
