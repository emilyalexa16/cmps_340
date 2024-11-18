package com.weblog.db.impl;

import java.sql.*;
import java.util.ArrayList;
import com.weblog.entity.Blogger;
import com.weblog.db.DAO.BloggerDAO;

public class BloggerDAOImpl implements BloggerDAO {

    private Connection connection;

    public BloggerDAOImpl(Connection db) {
        this.connection = db;
    }

    @Override
    public Blogger insert(Blogger blogger) {
        String sql = "INSERT INTO blogger VALUES (?, ?, ?, ?)";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, blogger.getEmail());
            ps.setString(2, blogger.getPassword());
            ps.setString(3, blogger.getName());
            ps.setString(4, blogger.getAddress());
            ps.executeUpdate();
        } catch (Exception e) { e.printStackTrace(); }
        return blogger;
    }

    @Override
    public ArrayList<Blogger> getAllBloggers() {
        ArrayList<Blogger> bloggers = new ArrayList<Blogger>();
        String sql = "SELECT * FROM blogger";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ResultSet rs = ps.executeQuery();
            while (rs.next()) { 
                Blogger blogger = new Blogger();
                blogger = resultSetToBlogger(rs);
                bloggers.add(blogger);
            }   
            rs.close();
        } catch (Exception e) { e.printStackTrace(); }
        return bloggers;
    }

    private Blogger resultSetToBlogger(ResultSet rs) throws SQLException {
        Blogger blogger = new Blogger();
        blogger.setEmail(rs.getString(1));
        blogger.setPassword(rs.getString(2));
        blogger.setName(rs.getString(3));
        blogger.setEmail(rs.getString(4));
        return blogger;
    }
}
