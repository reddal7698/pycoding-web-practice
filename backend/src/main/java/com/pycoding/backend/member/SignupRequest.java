package com.pycoding.backend.member;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record SignupRequest(
        @NotBlank(message = "아이디를 입력해 주세요.")
        @Pattern(regexp = "[a-z][a-z0-9]{3,19}",
                 message = "영문 소문자로 시작하는 소문자와 ㅅㅅ자 4~20자를 입력하세요.")
        String username,

        @NotBlank(message = "비밀번호를 입력해 주세요.")
        @Size(min = 5, max = 128, message = "비밀번호는 5~128자로 입력하세요.")
        String password,

        @NotBlank(message = "비밀번호를 다시 입력해 주세요.")
        String passwordConfirm
) {
    @Override
    public String toString() {
        return "SignupRequest[비공개]";
    }
}
