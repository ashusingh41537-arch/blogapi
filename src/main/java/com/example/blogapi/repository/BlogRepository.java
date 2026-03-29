package com.example.blogapi.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import com.example.blogapi.model.Blog;

public interface BlogRepository extends MongoRepository<Blog, String> {
}