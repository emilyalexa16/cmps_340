package com.weblog.service.impl;

import java.util.List;
import com.weblog.db.Repository;
import com.weblog.entity.Blog;
import com.weblog.service.managers.BlogManager;

public class BlogManagerImpl implements BlogManager {

    private Repository repository;

    public BlogManagerImpl(Repository repository) {
        this.repository = repository;
    }

    @Override
    public Blog createBlog(Blog blog) {
        return repository.insertBlog(blog);
    }

    @Override
    public List<Blog> getAllBlogs() {
        return repository.getAllBlogs();
    }

    @Override
    public List<Blog> getAllBlogsOf(String bloggerEmail) {
        return repository.getAllBlogsOf(bloggerEmail);
    }

    @Override
    public List<Blog> getPublicBlogsOf(String bloggerEmail) {
        return repository.getPublicBlogsOf(bloggerEmail);
    }

}
