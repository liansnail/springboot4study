package com.study.springboot4study.dto;

/**
 * API v1 Response - Basic user info only
 */
public record UserResponseV1(
    Long id,
    String name,
    String email
) {
    public static UserResponseV1 from(com.study.springboot4study.domain.User user) {
        return new UserResponseV1(user.getId(), user.getName(), user.getEmail());
    }
}
