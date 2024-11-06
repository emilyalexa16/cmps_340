package com.weblog;

import java.sql.*;
import java.text.SimpleDateFormat;

public class WeBlog {
    private static Connection db;
    public static void main(String[] args) throws SQLException {
        db = DriverManager.getConnection("jdbc:postgresql://localhost:5432/docker", "docker", "pswd-docker");

        String sql = "SELECT *  FROM book";
        try (PreparedStatement ps = db.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                System.out.println(rs.getString(1) + "--" + rs.getString(2));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        accessSerialAndSystemTime();
    }

    /* Shows how to usee the SERIAL data type to auto-increment an ID attribute and how to insert
     * and retrieve the current system time into the database. The method creates a table with 
     * a SERIAL attribute and a TIMESTAMP attribute, inserts two rows with the ID returned, retrieve
     * and display TIMESTAMP with JDBC. The table is dropped at the end. 
     */
    private static void accessSerialAndSystemTime() {
        String tableName = "serial_timestamp";
        createSerialTimestampTable(tableName);
        InsertSerialIdAndTimestamp(tableName);
        InsertSerialIdAndTimestamp(tableName);
        getSerialIdAndTimestamp(tableName);
        dropSampleTable(tableName);
    }
    private static void createSerialTimestampTable(String tableName) {
        // Use SERIAL as data type for auto-increment attribute
        // use TIMESTAMP as data type for attributes of DATE + TIME.  
        String sql = "CREATE TABLE " + tableName + "(id SERIAL, date_time TIMESTAMP)";
        try (PreparedStatement ps = db.prepareStatement(sql);) {
            ps.executeUpdate();
        }
        catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private static void InsertSerialIdAndTimestamp(String tableName) {
        // DEFAULT: allows DBMS to use the next generated value. 
        // CURRENT_TIMESTAMP: returns current date+time in the format of YYYY-MM-DD hh:mm:ss.nnnnnn
        String sql = "INSERT INTO " + tableName + "(Id, date_time) VALUES (DEFAULT, CURRENT_TIMESTAMP);";
        try (PreparedStatement ps = db.prepareStatement(sql,  Statement.RETURN_GENERATED_KEYS)) {
            ps.executeUpdate();
            // to retrieve the new auto-generated ID
            long newId = -1;
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    newId = rs.getLong(1);
                    System.out.println("Auto-Key: " + newId);
                }
            }
        }
        catch (SQLException e) {
            e.printStackTrace();
        }
    }
    private static void getSerialIdAndTimestamp(String tableName) {
        // format the TIMESTAMP as strings
        SimpleDateFormat sdf = new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        String sql = "SELECT *  FROM " + tableName;
        try (PreparedStatement ps = db.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                System.out.println(rs.getInt(1) + ", " + sdf.format(rs.getTimestamp(2)));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private static void dropSampleTable(String tableName) {
        String sql = "DROP TABLE " + tableName;
        try (PreparedStatement ps = db.prepareStatement(sql);) {
            ps.executeUpdate();
        }
        catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
