package com.fundforward.dao;

import com.fundforward.config.DBConnection;
import com.fundforward.model.User;
import java.sql.*;

public class UserDAO {
    public boolean register(String name, String email, String passwordHash) throws SQLException {
        String sql = "INSERT INTO users(full_name,email,password_hash) VALUES(?,?,?)";
        try (Connection c=DBConnection.getConnection(); PreparedStatement ps=c.prepareStatement(sql)) {
            ps.setString(1,name); ps.setString(2,email); ps.setString(3,passwordHash);
            return ps.executeUpdate()==1;
        }
    }

    public String getPasswordHash(String email) throws SQLException {
        String sql="SELECT password_hash FROM users WHERE email=?";
        try(Connection c=DBConnection.getConnection(); PreparedStatement ps=c.prepareStatement(sql)){
            ps.setString(1,email);
            try(ResultSet rs=ps.executeQuery()){ return rs.next()?rs.getString(1):null; }
        }
    }

    public User findByEmail(String email) throws SQLException {
        String sql="SELECT id,full_name,email,role FROM users WHERE email=?";
        try(Connection c=DBConnection.getConnection(); PreparedStatement ps=c.prepareStatement(sql)){
            ps.setString(1,email);
            try(ResultSet rs=ps.executeQuery()){
                return rs.next()?new User(rs.getInt("id"),rs.getString("full_name"),
                        rs.getString("email"),rs.getString("role")):null;
            }
        }
    }
}
