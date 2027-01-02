package com.pycoding.backend.post;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

@RestControllerAdvice(assignableTypes = PostController.class)
public class PostExceptionHandler {
    public record ErrorBody(int status, String message, Map<String, String> errors) {}

    @ExceptionHandler(PostMissingException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ErrorBody missing() {
        return new ErrorBody(404, "게시글을 찾을 수 없습니다.", Map.of());
    }

    @ExceptionHandler(PostPermissionException.class)
    @ResponseStatus(HttpStatus.FORBIDDEN)
    public ErrorBody forbiden() {
        return new ErrorBody(403, "작성자만 변경할 수 있습니다.", Map.of());
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ErrorBody invalid(MethodArgumentNotValidException ex) {
        Map<String, String> errors = new LinkedHashMap<>();
        for(var e : ex.getBindingResult().getFieldErrors()) {
            errors.putIfAbsent(e.getField(), e.getDefaultMessage());
        }
        return new ErrorBody(400, "입력값을 확인해 주세요.", errors);
    }

    @ExceptionHandler({HttpMessageNotReadableException.class, MethodArgumentTypeMismatchException.class})
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ErrorBody malformed() {
        return new ErrorBody(400, "번호와 JSON 형식을 확인해 주세요.", Map.of());
    }

    @ExceptionHandler(DataIntegrityViolationException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public ErrorBody conflict() {
        return new ErrorBody(409, "연결된 데이터와 저장 조건을 확인해 주세요", Map.of());
    }
}

class PostPermissionException extends RuntimeException {}
