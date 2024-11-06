package com.weblog;

import java.sql.*;
import java.text.SimpleDateFormat;

public class WeBlog {
    public static void main(String[] args) throws SQLException {
        Connection db = DriverManager.getConnection("jdbc:postgresql://localhost:5432/docker", "docker", "pswd-docker");

        String sql = "SELECT *  FROM book";
        try (PreparedStatement ps = db.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                System.out.println(rs.getString(1) + "--" + rs.getString(2));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        SimpleDateFormat sdf = new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        sql = "SELECT *  FROM sample";
        try (PreparedStatement ps = db.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                System.out.println(rs.getInt(1) + "--" + sdf.format(rs.getTimestamp(2)));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

    }
}
