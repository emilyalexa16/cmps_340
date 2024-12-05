package com.weblog.db.impl;

import java.sql.*;
import com.weblog.entity.Blogger;
import com.weblog.entity.Reader;
import com.weblog.db.DAO.ReaderDAO;

public class ReaderDAOImpl implements ReaderDAO {

    private Connection connection;
    
    public ReaderDAOImpl(Connection db) { 
        this.connection = db;
    }

    @Override
    public Reader insert(Reader reader) {
        String sql = "INSERT INTO reader VALUES (?, ?)";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, reader.getBloggerEmail());
            ps.setString(2, reader.getFollowerEmail());
            ps.executeUpdate();
        } catch (Exception e) { e.printStackTrace(); }
        return reader;
    }

    public boolean isValidPair(Blogger blogger, Blogger follower) {
        boolean isTuple = false; 
        String sql = "SELECT * FROM reader WHERE blogger_email = ? AND follower_email = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, blogger.getEmail());
            ps.setString(2, follower.getEmail());
            ResultSet rs = ps.executeQuery();
            if (rs.next()) { isTuple = true; }
        } catch (Exception e) { e.printStackTrace(); }
        return isTuple;
    }
    
}
