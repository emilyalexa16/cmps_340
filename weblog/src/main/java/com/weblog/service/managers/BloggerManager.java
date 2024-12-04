package com.weblog.service.managers;

import java.util.List;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import com.weblog.entity.Blogger;
import com.weblog.entity.BloggerInterest;

public interface BloggerManager {
    public Blogger createBlogger(Blogger blogger);
    public BloggerInterest createBloggerInterest(BloggerInterest interest);
    public Blogger getBlogger(String email);
    public List<Blogger> getAllBloggers();
    public boolean bloggerIsValid(String email, String password, BCryptPasswordEncoder encoder);
}
