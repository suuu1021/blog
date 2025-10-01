package com.example.blog.board;

import com.example.blog.user.User;
import lombok.Builder;
import lombok.Data;

public class BoardResponse {

    @Data
    public static class ListDTO {
        private Long id;
        private String title;
        private String content;
        private String writerName;
        private String createdAt;

        @Builder
        public ListDTO(Board board) {
            this.id = board.getId();
            this.title = board.getTitle();
            this.content = board.getContent();
            this.writerName = board.getWriterName();
            this.createdAt = board.getTime();
        }
    }

    @Data
    public static class DetailDTO {
        private Long id;
        private String title;
        private String content;
        private String writerName;
        private String createdAt;
        private boolean isBoardOwner;

        @Builder
        public DetailDTO(Board board, User sessionUser) {
            this.id = board.getId();
            this.title = board.getTitle();
            this.content = board.getContent();
            this.writerName = board.getWriterName();
            this.createdAt = board.getTime();
            this.isBoardOwner = sessionUser != null && board.isBoardOwner(sessionUser.getId());
        }
    }

    @Data
    public static class SaveDTO {
        private Long id;
        private String title;
        private String content;
        private String writerName;
        private String createdAt;

        @Builder
        public SaveDTO(Board board) {
            this.id = board.getId();
            this.title = board.getTitle();
            this.content = board.getContent();
            this.writerName = board.getWriterName();
            this.createdAt = board.getTime();
        }
    }

    @Data
    public static class UpdateDTO {
        private Long id;
        private String title;
        private String content;
        private String writerName;
        private String createdAt;

        @Builder
        public UpdateDTO(Board board) {
            this.id = board.getId();
            this.title = board.getTitle();
            this.content = board.getContent();
            this.writerName = board.getWriterName();
            this.createdAt = board.getTime();
        }
    }
}
