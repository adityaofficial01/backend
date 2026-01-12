package com.aadiverse.app.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController

@RequestMapping("/api/test")
public class TestController {
    @GetMapping
    public String testProtectedApi() {
        System.out.println("\uD83D\uDD25 JWT FILTER CALLED\n");
        return "✅ You accessed a protected API!";
    }
}
