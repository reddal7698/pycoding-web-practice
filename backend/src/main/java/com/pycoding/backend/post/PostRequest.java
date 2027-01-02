package com.pycoding.backend.post;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record PostRequest(
        @NotBlank(message = "제목을 입력해 주세요.")
        @Size(max = 100, message = "제목은 100자 이내로 입력하세요.")
        String title,

        @NotBlank(message = "본문을 입력해 주세요.")
        @Size(max = 5000, message = "본문은 5000자 이내로 입력하세요.")
        String content
) {}
