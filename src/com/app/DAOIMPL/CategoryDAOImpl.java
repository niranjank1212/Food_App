package com.app.DAOIMPL;
import com.app.DAO.CategoryDAO; import com.app.MODEL.Category;
import com.app.UTILITY.DBConnection; import java.sql.*; import java.util.*;
public class CategoryDAOImpl implements CategoryDAO {
    private Connection conn(){return DBConnection.getConnection();}
    private Category map(ResultSet rs) throws SQLException {
        Category c=new Category();
        c.setCategoryId(rs.getInt("category_id")); c.setCategoryName(rs.getString("category_name"));
        c.setDescription(rs.getString("description")); c.setImageUrl(rs.getString("image_url"));
        c.setActive(rs.getBoolean("is_active")); return c;
    }
    public boolean addCategory(Category c){
        try(PreparedStatement ps=conn().prepareStatement("INSERT INTO categories(category_name,description) VALUES(?,?)")){
            ps.setString(1,c.getCategoryName()); ps.setString(2,c.getDescription());
            return ps.executeUpdate()>0;
        }catch(SQLException e){e.printStackTrace();return false;}
    }
    public Category getCategoryById(int id){
        try(PreparedStatement ps=conn().prepareStatement("SELECT * FROM categories WHERE category_id=?")){
            ps.setInt(1,id); ResultSet rs=ps.executeQuery(); if(rs.next()) return map(rs);
        }catch(SQLException e){e.printStackTrace();}
        return null;
    }
    public List<Category> getAllCategories(){
        List<Category> list=new ArrayList<>();
        try(Statement st=conn().createStatement();ResultSet rs=st.executeQuery("SELECT * FROM categories")){
            while(rs.next()) list.add(map(rs));
        }catch(SQLException e){e.printStackTrace();}
        return list;
    }
    public List<Category> getActiveCategories(){
        List<Category> list=new ArrayList<>();
        try(Statement st=conn().createStatement();ResultSet rs=st.executeQuery("SELECT * FROM categories WHERE is_active=TRUE")){
            while(rs.next()) list.add(map(rs));
        }catch(SQLException e){e.printStackTrace();}
        return list;
    }
    public boolean updateCategory(Category c){
        try(PreparedStatement ps=conn().prepareStatement("UPDATE categories SET category_name=?,description=? WHERE category_id=?")){
            ps.setString(1,c.getCategoryName()); ps.setString(2,c.getDescription()); ps.setInt(3,c.getCategoryId());
            return ps.executeUpdate()>0;
        }catch(SQLException e){e.printStackTrace();return false;}
    }
    public boolean deleteCategory(int id){
        try(PreparedStatement ps=conn().prepareStatement("DELETE FROM categories WHERE category_id=?")){
            ps.setInt(1,id); return ps.executeUpdate()>0;
        }catch(SQLException e){e.printStackTrace();return false;}
    }
}
