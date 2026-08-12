package com.app.task.management.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;
import reactor.core.publisher.Mono;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table("users")
public class User {

    @Id
    private Long id;

    @Column("name")
    private String name;

    @Column ("email")
    private String email;

    @Column ("oauth_provider")
    private String oauthProvider;

    @Column("oauth_id")
    private String oauthId;

    @Column("role")
    private String role;

    @Column("created_at")
    private LocalDateTime createdAt;


}
