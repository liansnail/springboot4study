package com.study.springboot4study.dto;

/**
 * API v2 Response - Extended user info with department and formatted fields
 */
public record UserResponseV2(
    Long id,
    String fullName,
    String emailAddress,
    String department,
    String displayName
) {
    public static UserResponseV2 from(com.study.springboot4study.domain.User user) {
        String displayName = user.getName() + " (" + user.getDepartment() + ")";
        return new UserResponseV2(
            user.getId(),
            user.getName(),
            user.getEmail(),
            user.getDepartment(),
            displayName
        );
    }
}
