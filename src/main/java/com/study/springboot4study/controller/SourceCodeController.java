package com.study.springboot4study.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.core.io.ResourceLoader;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.Map;

/**
 * Controller to serve source code files for the study hub frontend.
 * This allows users to view actual Java code alongside testing the APIs.
 */
@RestController
@RequestMapping("/api/source")
@CrossOrigin(origins = "*")
public class SourceCodeController {

    private static final String BASE_PATH = "src/main/java/com/study/springboot4study";

    /**
     * Get source code for a specific file
     */
    @GetMapping("/{category}/{filename}")
    public ResponseEntity<Map<String, Object>> getSourceCode(
            @PathVariable String category,
            @PathVariable String filename) {

        String filePath = switch (category) {
            case "controller" -> BASE_PATH + "/controller/" + filename + ".java";
            case "dto" -> BASE_PATH + "/dto/" + filename + ".java";
            case "domain" -> BASE_PATH + "/domain/" + filename + ".java";
            case "repository" -> BASE_PATH + "/repository/" + filename + ".java";
            case "config" -> BASE_PATH + "/config/" + filename + ".java";
            default -> null;
        };

        if (filePath == null) {
            return ResponseEntity.badRequest().build();
        }

        try {
            Path path = Paths.get(filePath);
            if (!Files.exists(path)) {
                return ResponseEntity.notFound().build();
            }

            String content = Files.readString(path, StandardCharsets.UTF_8);

            Map<String, Object> response = new HashMap<>();
            response.put("filename", filename + ".java");
            response.put("path", filePath);
            response.put("content", content);
            response.put("language", "java");

            return ResponseEntity.ok(response);
        } catch (IOException e) {
            return ResponseEntity.internalServerError().build();
        }
    }

    /**
     * Get a summary of all available source files
     */
    @GetMapping("/files")
    public ResponseEntity<Map<String, Object>> getAvailableFiles() {
        Map<String, Object> files = new HashMap<>();

        files.put("controllers", new String[]{
            "UserController",
            "SourceCodeController"
        });

        files.put("dtos", new String[]{
            "UserResponseV1",
            "UserResponseV2"
        });

        files.put("domains", new String[]{
            "User"
        });

        files.put("repositories", new String[]{
            "UserRepository"
        });

        files.put("configs", new String[]{
            "DataInitializer"
        });

        return ResponseEntity.ok(files);
    }

    /**
     * Get application configuration (application.yml)
     */
    @GetMapping("/config/application")
    public ResponseEntity<Map<String, Object>> getApplicationConfig() {
        try {
            Path path = Paths.get("src/main/resources/application.yml");
            String content = Files.readString(path, StandardCharsets.UTF_8);

            Map<String, Object> response = new HashMap<>();
            response.put("filename", "application.yml");
            response.put("path", "src/main/resources/application.yml");
            response.put("content", content);
            response.put("language", "yaml");

            return ResponseEntity.ok(response);
        } catch (IOException e) {
            return ResponseEntity.internalServerError().build();
        }
    }
}
