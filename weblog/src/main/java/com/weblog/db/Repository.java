package com.weblog.db;

import java.util.ArrayList;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import com.weblog.entity.Blog;
import com.weblog.entity.Blogger;
import com.weblog.entity.BloggerInterest;
import com.weblog.entity.Reader;
import com.weblog.db.DAO.BlogDAO;
import com.weblog.db.DAO.BloggerDAO;
import com.weblog.db.DAO.BloggerInterestDAO;
import com.weblog.db.DAO.ReaderDAO;

public class Repository {
    private BlogDAO blogDAO;
    private BloggerDAO bloggerDAO;
    private BloggerInterestDAO bloggerInterestDAO;
    private ReaderDAO readerDAO;

    public Repository(BlogDAO blogDAO, BloggerDAO bloggerDAO, 
                      BloggerInterestDAO bloggerInterestDAO, ReaderDAO readerDAO) {
        this.blogDAO = blogDAO;
        this.bloggerDAO = bloggerDAO;
        this.bloggerInterestDAO = bloggerInterestDAO;
        this.readerDAO = readerDAO;
    }

    // Blog methods

    public Blog insertBlog(Blog blog) {
        return blogDAO.insert(blog);
    }

    public ArrayList<Blog> getAllBlogs() {
        return blogDAO.getAllBlogs();
    }

    public ArrayList<Blog> getAllBlogsOf(String bloggerEmail) {
        return blogDAO.getAllBlogsOf(bloggerEmail);
    }

    public ArrayList<Blog> getPublicBlogsOf(String bloggerEmail) {
        return blogDAO.getPublicBlogsOf(bloggerEmail);
    }

    // Blogger methods

    public Blogger insertBlogger(Blogger blogger) {
        return bloggerDAO.insert(blogger);
    }

    public BloggerInterest insertBloggerInterest(BloggerInterest interest) {
        return bloggerInterestDAO.insert(interest);
    }

    public ArrayList<Blogger> getAllBloggers() {
        return bloggerDAO.getAllBloggers();
    }

    public Blogger getBlogger(String email) {
        return bloggerDAO.getBlogger(email);
    }

    public boolean bloggerIsValid(String email, String password, BCryptPasswordEncoder encoder) {
        return bloggerDAO.isValid(email, password, encoder);
    }

    // Reader methods

    public Reader insertReader(Reader reader) {
        return readerDAO.insert(reader);
    }

    public boolean isValidPair(Blogger blogger, Blogger follower) {
        return readerDAO.isValidPair(blogger, follower);
    }

}
