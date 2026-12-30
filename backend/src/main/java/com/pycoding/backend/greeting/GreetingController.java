package com.pycoding.backend.greeting;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class GreetingController {
    @GetMapping("/api/greeting")
    public Map<String, String> greeting() {
        return Map.of("message", "안녕하세요, 파이코딩입니다!");
    }
}
