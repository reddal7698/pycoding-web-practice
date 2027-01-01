package com.pycoding.backend.member;

import java.util.Map;

public record SignupError(int status, String message, Map<String, String> errors) {

}
