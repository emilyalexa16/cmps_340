package com.weblog.db.impl;

import java.sql.Connection;
import java.sql.PreparedStatement;

import com.weblog.entity.BloggerInterest;
import com.weblog.db.DAO.BloggerInterestDAO;

public class BloggerInterestDAOImpl implements BloggerInterestDAO {

    private Connection connection;

    public BloggerInterestDAOImpl(Connection db) {
        this.connection = db;
    }

    @Override
    public BloggerInterest insert(BloggerInterest interest) {
        String sql = "INSERT INTO blogger_interest VALUES (?, ?)";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, interest.getEmail());
            ps.setString(2, interest.getInterest());
            ps.executeUpdate();
        } catch (Exception e) { e.printStackTrace(); }
        return interest;
    }
}
