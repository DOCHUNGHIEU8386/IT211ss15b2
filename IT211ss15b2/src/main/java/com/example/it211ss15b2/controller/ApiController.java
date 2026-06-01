package com.example.it211ss15b2.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ApiController {

    @PostMapping("/api/auth/register")
    public String register() {
        return "Register Success";
    }

    @PostMapping("/api/auth/login")
    public String login() {
        return "Login Success";
    }

    @GetMapping("/api/customers")
    public String customers() {
        return "Protected Customer Data";
    }

    @GetMapping("/")
    public String home() {
        return "Home Page";
    }
}