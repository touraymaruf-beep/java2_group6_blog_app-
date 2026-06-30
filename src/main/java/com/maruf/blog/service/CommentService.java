package com.maruf.blog.service;

import com.maruf.blog.dto.CommentRequest;
import com.maruf.blog.dto.CommentResponse;

import java.util.List;

public interface CommentService {
    CommentResponse createComment(CommentRequest request);
    List<CommentResponse> getAllComments();
    CommentResponse getCommentById(Long id);
    List<CommentResponse> getCommentsByPostId(Long postId);
    List<CommentResponse> getCommentsByUserId(Long userId);
    CommentResponse updateComment(Long id, CommentRequest request);
    void deleteComment(Long id);
}
