package com.weblog.db.impl;

import java.sql.*;
import java.util.ArrayList;
import com.weblog.db.DAO.BlogDAO;
import com.weblog.entity.Blog;

public class BlogDAOImpl implements BlogDAO {
    
    private Connection connection;

    public BlogDAOImpl(Connection db) {
        this.connection = db;
    }

    @Override
    public Blog insert(Blog blog) {
        String sql = "INSERT INTO blog VALUES (DEFAULT, ?, ?, ?, CURRENT_TIMESTAMP, ?)";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, blog.getTitle());
            ps.setString(2, blog.getBody());
            ps.setBoolean(3, blog.getPrivacy());
            ps.setString(4, blog.getEmail());
            ps.executeUpdate();
        } catch (Exception e) { e.printStackTrace(); }
        return blog;
    }

    @Override
    public ArrayList<Blog> getAllBlogs() {
        ArrayList<Blog> blogs = new ArrayList<Blog>();
        String sql = "SELECT blog.*, blogger.name from blog NATURAL JOIN blogger";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ResultSet rs = ps.executeQuery();
            while (rs.next()) { 
                Blog blog = new Blog();
                blog = resultSetToBlog(rs);
                blogs.add(blog);
            }
            rs.close();
        } catch (Exception e) { e.printStackTrace(); }
        return blogs;
    }

    @Override
    public ArrayList<Blog> getAllBlogsOf(String bloggerEmail) {
        ArrayList<Blog> blogs = new ArrayList<Blog>();
        String sql = "SELECT blog.*, blogger.name from blog NATURAL JOIN blogger WHERE blog.email = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, bloggerEmail);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) { 
                Blog blog = new Blog();
                blog = resultSetToBlog(rs);
                blogs.add(blog);
            }
            rs.close();
        } catch (Exception e) { e.printStackTrace(); }
        return blogs;
    }

    @Override
    public ArrayList<Blog> getPublicBlogsOf(String bloggerEmail) {
        ArrayList<Blog> blogs = new ArrayList<Blog>();
        String sql = "SELECT blog.*, blogger.name from blog NATURAL JOIN blogger WHERE blog.is_private = false AND blog.email = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, bloggerEmail);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) { 
                Blog blog = new Blog();
                blog = resultSetToBlog(rs);
                blogs.add(blog);
            }
            rs.close();
        } catch (Exception e) { e.printStackTrace(); }
        return blogs;
    }

    private Blog resultSetToBlog(ResultSet rs) throws SQLException {
        Blog blog = new Blog();
        blog.setId(rs.getInt(1));
        blog.setTitle(rs.getString(2));
        blog.setBody(rs.getString(3));
        //! this used to be rs.getString not boolean!
        blog.setPrivacy(rs.getString(4));
        blog.setDateTime(rs.getString(5));
        blog.setEmail(rs.getString(6));
        blog.setBloggerName(rs.getString(7));
        return blog;
    }
    
}

