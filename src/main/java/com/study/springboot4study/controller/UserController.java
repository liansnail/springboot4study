package com.study.springboot4study.controller;

import com.study.springboot4study.domain.User;
import com.study.springboot4study.dto.UserResponseV1;
import com.study.springboot4study.dto.UserResponseV2;
import com.study.springboot4study.repository.UserRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * User API Controller demonstrating API versioning strategies.
 *
 * This controller shows both path-based and header-based versioning approaches.
 * Path-based: /api/v1/users and /api/v2/users
 * Header-based: Use X-API-Version header with value "v1" or "v2"
 */
@RestController
public class UserController {

    private final UserRepository userRepository;

    public UserController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // ==================== PATH-BASED VERSIONING ====================

    /**
     * Get all users - Version 1 (Path-based)
     * Returns basic user information: id, name, email
     *
     * Usage: curl http://localhost:4040/api/v1/users
     */
    @GetMapping("/api/v1/users")
    public ResponseEntity<List<UserResponseV1>> getAllUsersV1() {
        List<UserResponseV1> users = userRepository.findAll().stream()
                .map(UserResponseV1::from)
                .toList();
        return ResponseEntity.ok(users);
    }

    /**
     * Get all users - Version 2 (Path-based)
     * Returns extended user information with department and display name
     *
     * Usage: curl http://localhost:4040/api/v2/users
     */
    @GetMapping("/api/v2/users")
    public ResponseEntity<List<UserResponseV2>> getAllUsersV2() {
        List<UserResponseV2> users = userRepository.findAll().stream()
                .map(UserResponseV2::from)
                .toList();
        return ResponseEntity.ok(users);
    }

    /**
     * Get user by ID - Version 1 (Path-based)
     */
    @GetMapping("/api/v1/users/{id}")
    public ResponseEntity<UserResponseV1> getUserByIdV1(@PathVariable Long id) {
        return userRepository.findById(id)
                .map(UserResponseV1::from)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * Get user by ID - Version 2 (Path-based)
     */
    @GetMapping("/api/v2/users/{id}")
    public ResponseEntity<UserResponseV2> getUserByIdV2(@PathVariable Long id) {
        return userRepository.findById(id)
                .map(UserResponseV2::from)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

}
