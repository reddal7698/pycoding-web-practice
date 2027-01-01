package com.pycoding.backend.member;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.LinkedHashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/members")
public class SignupController {
    private final SignupService service;

    public SignupController(SignupService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<?> signup(@Valid @RequestBody SignupRequest request, BindingResult result) {
        Map<String, String> errors = new LinkedHashMap<>();
        for(var error : result.getFieldErrors()) {
            String field = error.getField();
            if("NotBlank".equals(error.getCode())) {
                errors.put(field, error.getDefaultMessage());
            } else {
                errors.putIfAbsent(field, error.getDefaultMessage());
            }
        }

        if(!errors.containsKey("password") && !errors.containsKey("passwordConfirm") && !request.password().equals(request.passwordConfirm())) {
            errors.put("passwordConfirm", "비밀번호가 일치하지 않습니다.");
        }

        if(!errors.isEmpty()) {
            return ResponseEntity.badRequest().body(new SignupError(400, "입력값을 확인해 주세요.", errors));
        }

        return ResponseEntity.status(201).body(service.register(request));
    }

    @ExceptionHandler(DuplicateUsernameException.class)
    public ResponseEntity<SignupError> duplicate() {
        String message = "이미 사용 중인 아이디입니다.";
        return ResponseEntity.status(409).body(new SignupError(409, message, Map.of("username", message)));
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<SignupError> malformed() {
        return ResponseEntity.badRequest().body(new SignupError(400, "JSON 형식을 확인해 주세요.", Map.of()));
    }
}
