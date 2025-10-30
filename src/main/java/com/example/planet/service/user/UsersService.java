package com.example.planet.service.user;

import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.planet.entity.Users;
import com.example.planet.repository.user.UsersRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UsersService {

    private final UsersRepository usersRepository;

    public Optional<Users> authenticate(String username, String password) {
        return usersRepository.findByUsernameAndPassword(username, password);
    }
}