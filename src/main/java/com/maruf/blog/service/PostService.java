package com.maruf.blog.service;
import com.maruf.blog.dto.PostRequest;
import com.maruf.blog.dto.PostResponse;

import java.util.List;


public interface PostService {

    // Create
    PostResponse createPost(PostRequest request);
    
    // Read all
    List<PostResponse> getAllPosts();
    
    // Read one
    PostResponse getPostById(Long id);
    
    // Update
    PostResponse updatePost(Long id, PostRequest request);
    
    // Delete
    void deletePost(Long id);
    
    // Search by category
    List<PostResponse> getPostsByCategory(String category);
}
