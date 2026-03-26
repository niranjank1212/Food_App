package com.app.DAO;
import com.app.MODEL.Category; import java.util.List;
public interface CategoryDAO {
    boolean addCategory(Category c);
    Category getCategoryById(int id);
    List<Category> getAllCategories();
    List<Category> getActiveCategories();
    boolean updateCategory(Category c);
    boolean deleteCategory(int id);
}
