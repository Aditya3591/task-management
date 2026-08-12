package com.app.task.management.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OAuthUserRequest {
    private String provider;
    private String oauthId;
    private String email;
    private String name;
}