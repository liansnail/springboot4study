package com.study.springboot4study.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

/**
 * Thymeleaf Page Controller for rendering HTML pages.
 * Uses server-side rendering with i18n support.
 */
@Controller
public class PageController {

    /**
     * Home page - shows concept selection grid
     */
    @GetMapping("/")
    public String home() {
        return "home";
    }

    /**
     * Lesson pages - dynamic routing for different lessons
     */
    @GetMapping("/lesson/{lessonId}")
    public String lesson(@PathVariable String lessonId) {
        return "lessons/" + lessonId;
    }
}
