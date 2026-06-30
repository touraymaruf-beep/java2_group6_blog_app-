package com.maruf.blog.repository;

import com.maruf.blog.entity.Post;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PostRepository extends JpaRepository<Post, Long> {
     List<Post> findByCategoryIgnoreCase(String category);
     List<Post> findByAuthorContainingIgnoreCase(String author);
     List<Post> findByTitleContainingIgnoreCase(String keyword);
}
