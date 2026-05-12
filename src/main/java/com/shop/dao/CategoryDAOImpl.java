package com.shop.dao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import com.shop.beans.Category;



public class CategoryDAOImpl implements CategoryDAO {
    @Override
    public List<Category> getAllCategories() {
        List<Category> categories = new ArrayList<>();
        String get_sql = "SELECT * FROM categories";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement i = conn.prepareStatement(get_sql);
             ResultSet d = i.executeQuery()) {
            while (d.next()) {
                Category category = new Category();
                category.setId(d.getInt("id"));
                category.setCode(d.getString("code")); 
                categories.add(category);
            }
        } 
        catch (SQLException e) { e.printStackTrace(); categories.add(getDefaultCategory()); }
        return categories;
    }


    @Override
    public Category getCategoryById(int categoryId) {
        String get_sql = "SELECT * FROM categories WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement i = conn.prepareStatement(get_sql)) {
            i.setInt(1, categoryId);
            ResultSet d = i.executeQuery();
            if (d.next()) {
                Category category = new Category();
                category.setId(d.getInt("id"));
                category.setCode(d.getString("code"));
                return category;
            }
        } 
        catch (SQLException e) {e.printStackTrace();}
        return getDefaultCategory();
    }


    private Category getDefaultCategory() {
    Category defaultCategory = new Category();
    defaultCategory.setId(-1); 
    defaultCategory.setCode("UNKNOWN");
    return defaultCategory;
    
}
}


