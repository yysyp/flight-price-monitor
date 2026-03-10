package com.example.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Hello Controller - REST API演示
 */
@RestController
@RequestMapping("/api")
public class HelloController {

    @GetMapping("/hello")
    public String hello() {
        return "Hello, Spring Boot 4!";
    }

    @GetMapping("/hello/name")
    public String helloName(@RequestParam(defaultValue = "World") String name) {
        return String.format("Hello, %s! Welcome to Spring Boot 4!", name);
    }

    @GetMapping("/info")
    public InfoResponse getInfo() {
        return new InfoResponse(
            "Spring Boot 4 Demo",
            "1.0.0",
            LocalDateTime.now().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME)
        );
    }

    /**
     * 信息响应DTO
     */
    public record InfoResponse(
        String applicationName,
        String version,
        String currentTime
    ) {}
}
