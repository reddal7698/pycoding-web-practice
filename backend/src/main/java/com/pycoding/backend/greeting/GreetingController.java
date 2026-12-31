package com.pycoding.backend.greeting;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class GreetingController {
    @GetMapping("/api/greeting")
    public Map<String, String> greeting() {
        return Map.of("message", "첫 연결에 성공했습니다!");
    }
}
