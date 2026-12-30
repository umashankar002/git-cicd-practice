
package com.practice;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class HelloController {

    @GetMapping("/api/hello")
    public String hello() {
        return "Hello from CI/CD application!";
    }

    @GetMapping("/api/status")
    public Map<String, String> status() {
        return Map.of(
            "status", "UP",
            "message", "Application is running!"
        );
    }
}
