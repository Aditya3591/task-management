package com.app.task.management.controller;

import com.app.task.management.dto.OAuthUserRequest;
import com.app.task.management.entity.User;
import com.app.task.management.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PostAuthorize;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

@RequestMapping("api/users")
@RestController
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/oauth-test")
    public Mono<ResponseEntity<User>> testOAuthLogin(@RequestBody OAuthUserRequest request) {
        return userService.findOrCreateOAuthUser(request)
                .map(ResponseEntity::ok);
    }


    @GetMapping("/{id}")
    public Mono<ResponseEntity<User>> getUserById(@PathVariable String id) {
        return userService.getUserById(Long.parseLong(id))
                .map(ResponseEntity::ok)
                .defaultIfEmpty(ResponseEntity.notFound().build());
    }


    @GetMapping
    public Mono<ResponseEntity<User>> getUserByEmail(@RequestParam String email) {
        return userService.getUserByEmail(email)
                .map(ResponseEntity::ok)
                .defaultIfEmpty(ResponseEntity.notFound().build());
    }
}

