package com.weblog.service.managers;

import java.util.List;
import com.weblog.entity.Blog;

public interface BlogManager {
    public Blog createBlog(Blog blog);
    public List<Blog> getAllBlogs();
}
