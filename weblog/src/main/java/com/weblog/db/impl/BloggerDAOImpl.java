package com.weblog.db.impl;

import java.sql.*;
import java.util.ArrayList;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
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
    public Blogger getBlogger(String email) {
        Blogger blogger = new Blogger();
        String sql = "SELECT * FROM blogger WHERE email = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, email);
            ResultSet rs = ps.executeQuery();
            rs.next();
            blogger = resultSetToBlogger(rs);
            rs.close();
        } catch (Exception e) { e.printStackTrace(); }
        return blogger;
    }

    @Override
    public ArrayList<Blogger> getAllBloggers() {
        ArrayList<Blogger> bloggers = new ArrayList<Blogger>();
        String sql = "SELECT email, name, address FROM blogger";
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

    @Override
    public boolean isValid(String email, String plainTextPassword, BCryptPasswordEncoder encoder) {
        boolean isValid = true;
        String truePassword = "";

        String sql = "SELECT email FROM blogger WHERE email = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, email);
            ResultSet rs = ps.executeQuery();
            if (!rs.next()) { return !isValid; }
            rs.close();
        } catch (Exception e) { e.printStackTrace(); }

        String sql2 = "SELECT password FROM blogger WHERE email = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql2)) {
            ps.setString(1, email);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) { truePassword = rs.getString(1); }
            rs.close();
        } catch (Exception e) { e.printStackTrace(); }

        isValid = encoder.matches(plainTextPassword, truePassword);
        return isValid;
    }

    private Blogger resultSetToBlogger(ResultSet rs) throws SQLException {
        Blogger blogger = new Blogger();
        blogger.setEmail(rs.getString(1));
        blogger.setName(rs.getString(2));
        blogger.setAddress(rs.getString(3));
        return blogger;
    }
}
