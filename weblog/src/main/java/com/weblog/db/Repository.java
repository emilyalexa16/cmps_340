package com.weblog.db;

import java.util.ArrayList;
import com.weblog.entity.Blog;
import com.weblog.entity.Blogger;
import com.weblog.db.DAO.BlogDAO;
import com.weblog.db.DAO.BloggerDAO;

public class Repository {
    private BlogDAO blogDAO;
    private BloggerDAO bloggerDAO;

    public Repository(BlogDAO blogDAO, BloggerDAO bloggerDAO) {
        this.blogDAO = blogDAO;
        this.bloggerDAO = bloggerDAO;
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

    public ArrayList<Blogger> getAllBloggers() {
        return bloggerDAO.getAllBloggers();
    }
}
