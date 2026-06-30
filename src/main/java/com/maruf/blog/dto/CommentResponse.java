package com.maruf.blog.dto;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class CommentResponse {
    private Long id;
    private String content;
    private Long postId;
    private String postTitle;
    private Long userId;
    private String username;
    private LocalDateTime createdAt;
}
