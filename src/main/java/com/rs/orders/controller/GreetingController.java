package com.rs.orders.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class GreetingController {

    @GetMapping("/greet")
    public ResponseEntity<Map<String, String>> greeting() {
        return
                ResponseEntity.ok(Map.of("message", "hello"));
    }
}
