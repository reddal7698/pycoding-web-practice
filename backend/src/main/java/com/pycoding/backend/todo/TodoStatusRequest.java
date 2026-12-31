package com.pycoding.backend.todo;

import jakarta.validation.constraints.NotNull;

public record TodoStatusRequest(
        @NotNull(message = "완료 여부를 지정해 주세요.")
        Boolean completed
) {
}
