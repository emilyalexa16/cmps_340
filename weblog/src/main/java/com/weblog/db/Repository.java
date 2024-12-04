package com.weblog.db;

import java.util.ArrayList;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import com.weblog.entity.Blog;
import com.weblog.entity.Blogger;
import com.weblog.entity.BloggerInterest;
import com.weblog.db.DAO.BlogDAO;
import com.weblog.db.DAO.BloggerDAO;
import com.weblog.db.DAO.BloggerInterestDAO;

public class Repository {
    private BlogDAO blogDAO;
    private BloggerDAO bloggerDAO;
    private BloggerInterestDAO bloggerInterestDAO;

    public Repository(BlogDAO blogDAO, BloggerDAO bloggerDAO, BloggerInterestDAO bloggerInterestDAO) {
        this.blogDAO = blogDAO;
        this.bloggerDAO = bloggerDAO;
        this.bloggerInterestDAO = bloggerInterestDAO;
    }

    public Blog insertBlog(Blog blog) {
        return blogDAO.insert(blog);
    }

    public ArrayList<Blog> getAllBlogs() {
        return blogDAO.getAllBlogs();
    }

    public Blogger insertBlogger(Blogger blogger) {
        return bloggerDAO.insert(blogger);
    }

    public BloggerInterest insertBloggerInterest(BloggerInterest interest) {
        return bloggerInterestDAO.insert(interest);
    }

    public ArrayList<Blogger> getAllBloggers() {
        return bloggerDAO.getAllBloggers();
    }

    public ArrayList<Blog> getAllBlogsOf(String bloggerEmail) {
        return blogDAO.getAllBlogsOf(bloggerEmail);
    }

    public ArrayList<Blog> getPublicBlogsOf(String bloggerEmail) {
        return blogDAO.getPublicBlogsOf(bloggerEmail);
    }

    public Blogger getBlogger(String email) {
        return bloggerDAO.getBlogger(email);
    }

    public boolean bloggerIsValid(String email, String password, BCryptPasswordEncoder encoder) {
        return bloggerDAO.isValid(email, password, encoder);
    }
}
