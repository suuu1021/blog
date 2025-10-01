package com.example.blog.user;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

public class UserRequest {

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class JoinDTO {

        @NotEmpty(message = "이메일을 입력하세요")
        @Email(message = "이메일 형식이 올바르지 않습니다")
        private String email;

        @NotEmpty(message = "비밀번호를 입력하세요")
        @Size(min = 6, max = 20, message = "비밀번호는 6자 이상 20자 이하로 입력해주세요")
        private String password;

        @NotEmpty(message = "사용자명을 입력하세요")
        private String username;

        public User toEntity() {
            return User.builder()
                    .email(this.email)
                    .password(this.password)
                    .username(this.username)
                    .build();
        }
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class LoginDTO {
        @NotEmpty(message = "사용자명을 입력하세요")
        private String username;

        @NotEmpty(message = "비밀번호를 입력하세요")
        @Size(min = 4, max = 20, message = "비밀번호는 4자 이상 20자 이하로 입력해주세요")
        private String password;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class UpdateDTO {

        @NotEmpty(message = "비밀번호를 입력하세요")
        @Size(min = 6, max = 20, message = "비밀번호는 6자 이상 20자 이하로 입력해주세요")
        private String password;

        @NotEmpty(message = "사용자명을 입력하세요")
        private String username;

        public User toEntity() {
            return User.builder()
                    .password(this.password)
                    .username(this.username)
                    .build();
        }
    }
}
