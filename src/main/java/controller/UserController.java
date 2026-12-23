
package com.example.springsecurityjwt.controller;

import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api")
public class UserController {

    @GetMapping("/user/dashboard")
    public Map<String, String> userDashboard(Authentication authentication) {

        return Map.of(
                "message", "Welcome to User Dashboard",
                "username", authentication.getName(),
                "access", "USER"
        );
    }

    @GetMapping("/admin/dashboard")
    public Map<String, String> adminDashboard(Authentication authentication) {

        return Map.of(
                "message", "Welcome to Admin Dashboard",
                "username", authentication.getName(),
                "access", "ADMIN"
        );
    }
}
