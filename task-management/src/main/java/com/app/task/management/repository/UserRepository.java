package com.app.task.management.repository;

import com.app.task.management.entity.User;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import reactor.core.publisher.Mono;

public interface UserRepository extends ReactiveCrudRepository<User, Long> {

    Mono<User> findByEmail(String email);

    Mono<User> findByOauthProviderAndOauthId(String oauthProvider, String oauthId);

    Mono<User> existsByEmail(String email);
}
