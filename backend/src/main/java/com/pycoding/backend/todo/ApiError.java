package com.pycoding.backend.todo;

import java.util.Map;

public record ApiError(int status, String  message, Map<String, String> errors) {
}
