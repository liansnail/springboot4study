package com.study.springboot4study.controller;

import com.study.springboot4study.dto.UserResponseV1;
import com.study.springboot4study.dto.UserResponseV2;
import com.study.springboot4study.repository.UserRepository;
import io.github.wimdeblauwe.htmx.spring.boot.mvc.HxRequest;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

/**
 * HTMX Fragment Controller.
 * Returns HTML fragments for HTMX-powered dynamic content.
 */
@Controller
@RequestMapping("/htmx")
public class HtmxController {

    private final UserRepository userRepository;

    public HtmxController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    /**
     * Returns formatted API response as HTML fragment for V1
     */
    @GetMapping("/api/v1/users")
    @HxRequest
    public String apiResponseV1(Model model) {
        List<UserResponseV1> users = userRepository.findAll().stream()
                .map(UserResponseV1::from)
                .toList();
        model.addAttribute("users", users);
        model.addAttribute("version", "V1");
        model.addAttribute("isV1", true);
        return "fragments/api-response :: response";
    }

    /**
     * Returns formatted API response as HTML fragment for V2
     */
    @GetMapping("/api/v2/users")
    @HxRequest
    public String apiResponseV2(Model model) {
        List<UserResponseV2> users = userRepository.findAll().stream()
                .map(UserResponseV2::from)
                .toList();
        model.addAttribute("users", users);
        model.addAttribute("version", "V2");
        model.addAttribute("isV1", false);
        return "fragments/api-response :: response";
    }
}
