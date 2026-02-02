package com.example.demo.controller;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {
    @PostMapping("/get-auth-token")
    public ResponseEntity<String> getToken(HttpServletResponse response) {
        Cookie authCookie = new Cookie("Authorization", "secrettoken");

        authCookie.setHttpOnly(true);
        authCookie.setSecure(true);
        authCookie.setMaxAge(7 * 24 * 60 * 60);
        authCookie.setPath("/");

        response.addCookie(authCookie);

        return ResponseEntity.ok("Login successful, auth cookie set.");
    }
}
