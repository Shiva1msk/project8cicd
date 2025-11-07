package com.example.project8cicd;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class Application {

    @GetMapping("/")
    public String home() {
        return "🚀 Java CI/CD Project 8 — Deployed on Kubernetes using Jenkins!";
    }

    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }
}
