package com.pycoding.backend.todo;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

public record TodoUpdateRequest(
        @NotBlank(message = "할 일 제목을 입력해 주세요")
        @Size(max = 100, message = "제목은 100자 이내로 입력해 주세요.")
        String title,
        LocalDate dueDate,
        @NotNull(message = "완료 여부를 지정해 주세요.")
        Boolean completed
) {
}
