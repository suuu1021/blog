package com.example.blog.board;

import com.example.blog.user.User;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.Data;

public class BoardRequest {

    @Data
    public static class SaveDTO {

        @NotEmpty(message = "제목을 입력하세요")
        @Size(min = 1, max = 100, message = "제목은 1~100자 이내로 작성해주세요")
        private String title;

        @NotEmpty(message = "내용을 입력하세요")
        @Size(min = 1, max = 5000, message = "내용은 1~5000자 이내로 작성해주세요")
        private String content;

        public Board toEntity(User user) {
            return Board.builder()
                    .title(this.title)
                    .content(this.content)
                    .user(user)
                    .build();
        }
    }

    @Data
    public static class UpdateDTO {

        @NotEmpty(message = "제목을 입력하세요")
        @Size(min = 1, max = 100, message = "제목은 1~100자 이내로 작성해주세요")
        private String title;

        @NotEmpty(message = "내용을 입력하세요")
        @Size(min = 1, max = 5000, message = "내용은 1~5000자 이내로 작성해주세요")
        private String content;
    }
}
