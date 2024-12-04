package com.weblog.service.impl;

import java.util.List;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import com.weblog.db.Repository;
import com.weblog.entity.Blogger;
import com.weblog.entity.BloggerInterest;
import com.weblog.service.managers.BloggerManager;

public class BloggerManagerImpl implements BloggerManager {

    private Repository repository;

    public BloggerManagerImpl(Repository repository) {
        this.repository = repository;
    }

    @Override
    public Blogger createBlogger(Blogger blogger) {
        return repository.insertBlogger(blogger);
    }

    @Override
    public BloggerInterest createBloggerInterest(BloggerInterest interest) {
        return repository.insertBloggerInterest(interest);
    }

    @Override
    public Blogger getBlogger(String email) {
        return repository.getBlogger(email);
    }
    
    @Override
    public List<Blogger> getAllBloggers() {
        return repository.getAllBloggers();
    }

    @Override
    public boolean bloggerIsValid(String email, String password, BCryptPasswordEncoder encoder) {
        return repository.bloggerIsValid(email, password, encoder);
    }

}
