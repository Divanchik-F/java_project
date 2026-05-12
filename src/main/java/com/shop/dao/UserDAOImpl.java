package com.shop.dao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import com.shop.beans.User;



public class UserDAOImpl implements UserDAO {
    @Override
    public boolean register(User user) {
        String insert_sql = "INSERT INTO users (name, email, password, role) VALUES (?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement i = conn.prepareStatement(insert_sql)) {
            i.setString(1, user.getName());
            i.setString(2, user.getEmail());
            i.setString(3, user.getPassword());
            i.setString(4, "USER");
            i.executeUpdate();
            return true;
        } 
        
        catch (SQLException e) { e.printStackTrace(); return false; }
    }



    @Override
    public User findByEmail(String email) {
        String get_sql = "SELECT * FROM users WHERE email = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement i = conn.prepareStatement(get_sql)) {
            i.setString(1, email);
            ResultSet d = i.executeQuery();
            if (d.next()) {
                User user = new User();
                user.setId(d.getInt("id"));
                user.setName(d.getString("name"));
                user.setEmail(d.getString("email"));
                user.setPassword(d.getString("password"));
                user.setRole(d.getString("role"));
                return user;
            }
        } 
        
        catch (SQLException e) { e.printStackTrace(); }
        return null;
    }
}
