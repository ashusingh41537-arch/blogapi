package com.example.blogapi.controller;

import java.util.List;
import org.springframework.web.bind.annotation.*;
import lombok.RequiredArgsConstructor;
import com.example.blogapi.model.Blog;
import com.example.blogapi.service.BlogService;
import com.example.blogapi.dto.BlogDTO;

@RestController
@RequestMapping("/api/blogs")
@CrossOrigin
@RequiredArgsConstructor
public class BlogController {


private final BlogService blogService;

@PostMapping
public Blog createBlog(@RequestBody BlogDTO blogDTO) {
    return blogService.createBlog(blogDTO);
}

@GetMapping
public List<Blog> getBlogs() {
    return blogService.getAllBlogs();
}

@GetMapping("/{id}")
public Blog getBlog(@PathVariable String id) {
    return blogService.getBlogById(id);
}

@PutMapping("/{id}")
public Blog updateBlog(@PathVariable String id,
                       @RequestBody BlogDTO blogDTO) {
    return blogService.updateBlog(id, blogDTO);
}

@DeleteMapping("/{id}")
public String deleteBlog(@PathVariable String id) {
    blogService.deleteBlog(id);
    return "Blog deleted successfully";
}


}
