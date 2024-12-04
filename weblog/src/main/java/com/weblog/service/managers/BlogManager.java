package com.weblog.service.managers;

import java.util.List;
import com.weblog.entity.Blog;

public interface BlogManager {
    public Blog createBlog(Blog blog);
    public List<Blog> getAllBlogs();
    public List<Blog> getAllBlogsOf(String bloggerEmail);
    public List<Blog> getPublicBlogsOf(String bloggerEmail);
}
