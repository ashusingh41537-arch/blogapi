package com.example.blogapi.service;

import java.util.List;
import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;
import com.example.blogapi.model.Blog;
import com.example.blogapi.repository.BlogRepository;
import com.example.blogapi.dto.BlogDTO;
import com.example.blogapi.exception.ResourceNotFoundException;

@Service
@RequiredArgsConstructor
public class BlogService {


private final BlogRepository blogRepository;

public Blog createBlog(BlogDTO blogDTO) {
    Blog blog = new Blog(null,
            blogDTO.getTitle(),
            blogDTO.getContent(),
            blogDTO.getAuthor());
    return blogRepository.save(blog);
}

public List<Blog> getAllBlogs() {
    return blogRepository.findAll();
}

public Blog getBlogById(String id) {
    return blogRepository.findById(id)
            .orElseThrow(() ->
                    new ResourceNotFoundException("Blog not found with id " + id));
}

public Blog updateBlog(String id, BlogDTO blogDTO) {
    Blog blog = getBlogById(id);
    blog.setTitle(blogDTO.getTitle());
    blog.setContent(blogDTO.getContent());
    blog.setAuthor(blogDTO.getAuthor());
    return blogRepository.save(blog);
}

public void deleteBlog(String id) {
    Blog blog = getBlogById(id);
    blogRepository.delete(blog);
}


}