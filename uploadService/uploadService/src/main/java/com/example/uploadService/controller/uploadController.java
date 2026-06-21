package com.example.uploadService.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class uploadController {
    @GetMapping("/")
    public String home() {
        return "Upload Service";
    }
}

