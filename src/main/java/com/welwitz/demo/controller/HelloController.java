package com.welwitz.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.welwitz.demo.annotation.RateLimit;

@RestController
public class HelloController {

    @GetMapping("/test")
    @RateLimit(limit = 5, window = 60)
    public String getSecureData() {
        return "This is protected data";
    }
}