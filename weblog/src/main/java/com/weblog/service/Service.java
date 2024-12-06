package com.weblog.service;

import java.util.List;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import com.weblog.entity.Blog;
import com.weblog.entity.Blogger;
import com.weblog.entity.BloggerInterest;
import com.weblog.entity.Reader;
import com.weblog.service.managers.BlogManager;
import com.weblog.service.managers.BloggerManager;
import com.weblog.service.managers.ReaderManager;

public class Service {
    private BlogManager blogManager;
    private BloggerManager bloggerManager;
    private ReaderManager readerManager;

    public Service(BlogManager blogManager, BloggerManager bloggerManager, 
                   ReaderManager readerManager) {
        this.blogManager = blogManager;
        this.bloggerManager = bloggerManager;
        this.readerManager = readerManager;
    }

    // Blog Management

    public Blog createBlog(Blog blog) {
        return blogManager.createBlog(blog);
    }

    public List<Blog> getAllBlogs() {
        return blogManager.getAllBlogs();
    }

    public List<Blog> getAllBlogsOf(String bloggerEmail) {
        return blogManager.getAllBlogsOf(bloggerEmail);
    }

    public List<Blog> getPublicBlogsOf(String bloggerEmail) {
        return blogManager.getPublicBlogsOf(bloggerEmail);
    }

    // Blogger Management

    public Blogger createBlogger(Blogger blogger) {
        return bloggerManager.createBlogger(blogger);
    }

    public BloggerInterest createBloggerInterest(BloggerInterest interest) {
        return bloggerManager.createBloggerInterest(interest);
    }

    public Blogger getBlogger(String email) {
        return bloggerManager.getBlogger(email);
    }

    public List<Blogger> getAllBloggers() {
        return bloggerManager.getAllBloggers();
    }

    public boolean bloggerIsValid(String email, String password, BCryptPasswordEncoder encoder) {
        return bloggerManager.bloggerIsValid(email, password, encoder);
    }

    // Reader Management

    public Reader createReader(Reader reader) {
        return readerManager.createReader(reader);
    }

    public boolean isValidPair(Blogger blogger, Blogger follower) {
        return readerManager.isValidPair(blogger, follower);
    }
}
