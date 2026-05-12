package com.shop.dao;
import java.util.List;
import com.shop.beans.Category;


public interface CategoryDAO {
    List<Category> getAllCategories();
    Category getCategoryById(int categoryId);
}
