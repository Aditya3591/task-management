package com.app.task.management.service;

import com.app.task.management.dto.OAuthUserRequest;
import com.app.task.management.entity.User;
import com.app.task.management.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

import java.time.LocalDateTime;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    public Mono<User> findOrCreateOAuthUser(OAuthUserRequest request) {
        return userRepository.findByOauthProviderAndOauthId(request.getProvider(), request.getOauthId())
                .switchIfEmpty(createNewUser(request));
    }

    private Mono<User> createNewUser(OAuthUserRequest request) {
        User newUser = User.builder()
                .name(request.getName())
                .email(request.getEmail())
                .oauthProvider(request.getProvider())
                .oauthId(request.getOauthId())
                .role("MEMBER")
                .createdAt(LocalDateTime.now())
                .build();

        return userRepository.save(newUser);
    }

    public Mono<User> getUserById(Long id) {
        return userRepository.findById(id);
    }

    public Mono<User> getUserByEmail(String email) {
        return userRepository.findByEmail(email);
    }
}