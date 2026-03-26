package com.app.DAOIMPL;
import com.app.DAO.MenuItemDAO; import com.app.MODEL.MenuItem;
import com.app.UTILITY.DBConnection; import java.sql.*; import java.util.*;
public class MenuItemDAOImpl implements MenuItemDAO {
    private Connection conn(){return DBConnection.getConnection();}
    private MenuItem map(ResultSet rs) throws SQLException {
        MenuItem m=new MenuItem();
        m.setItemId(rs.getInt("item_id")); m.setRestaurantId(rs.getInt("restaurant_id"));
        m.setCategoryId(rs.getInt("category_id")); m.setItemName(rs.getString("item_name"));
        m.setDescription(rs.getString("description")); m.setPrice(rs.getDouble("price"));
        m.setImageUrl(rs.getString("image_url")); m.setVegetarian(rs.getBoolean("is_vegetarian"));
        m.setAvailable(rs.getBoolean("is_available")); m.setDiscountPercentage(rs.getDouble("discount_percentage"));
        m.setRating(rs.getDouble("rating")); m.setCreatedAt(rs.getTimestamp("created_at"));
        return m;
    }
    public boolean addMenuItem(MenuItem m){
        String sql="INSERT INTO menu_items(restaurant_id,category_id,item_name,description,price,is_vegetarian,discount_percentage) VALUES(?,?,?,?,?,?,?)";
        try(PreparedStatement ps=conn().prepareStatement(sql)){
            ps.setInt(1,m.getRestaurantId()); ps.setInt(2,m.getCategoryId());
            ps.setString(3,m.getItemName()); ps.setString(4,m.getDescription());
            ps.setDouble(5,m.getPrice()); ps.setBoolean(6,m.isVegetarian());
            ps.setDouble(7,m.getDiscountPercentage()); return ps.executeUpdate()>0;
        }catch(SQLException e){e.printStackTrace();return false;}
    }
    public MenuItem getMenuItemById(int id){
        try(PreparedStatement ps=conn().prepareStatement("SELECT * FROM menu_items WHERE item_id=?")){
            ps.setInt(1,id); ResultSet rs=ps.executeQuery(); if(rs.next()) return map(rs);
        }catch(SQLException e){e.printStackTrace();}
        return null;
    }
    public List<MenuItem> getMenuItemsByRestaurant(int rid){
        List<MenuItem> list=new ArrayList<>();
        try(PreparedStatement ps=conn().prepareStatement("SELECT * FROM menu_items WHERE restaurant_id=?")){
            ps.setInt(1,rid); ResultSet rs=ps.executeQuery(); while(rs.next()) list.add(map(rs));
        }catch(SQLException e){e.printStackTrace();}
        return list;
    }
    public List<MenuItem> getAvailableMenuItemsByRestaurant(int rid){
        List<MenuItem> list=new ArrayList<>();
        try(PreparedStatement ps=conn().prepareStatement("SELECT * FROM menu_items WHERE restaurant_id=? AND is_available=TRUE")){
            ps.setInt(1,rid); ResultSet rs=ps.executeQuery(); while(rs.next()) list.add(map(rs));
        }catch(SQLException e){e.printStackTrace();}
        return list;
    }
    public List<MenuItem> getVegetarianItems(int rid){
        List<MenuItem> list=new ArrayList<>();
        try(PreparedStatement ps=conn().prepareStatement("SELECT * FROM menu_items WHERE restaurant_id=? AND is_vegetarian=TRUE AND is_available=TRUE")){
            ps.setInt(1,rid); ResultSet rs=ps.executeQuery(); while(rs.next()) list.add(map(rs));
        }catch(SQLException e){e.printStackTrace();}
        return list;
    }
    public List<MenuItem> searchMenuItems(String term){
        List<MenuItem> list=new ArrayList<>();
        try(PreparedStatement ps=conn().prepareStatement("SELECT * FROM menu_items WHERE item_name LIKE ? AND is_available=TRUE")){
            ps.setString(1,"%"+term+"%"); ResultSet rs=ps.executeQuery(); while(rs.next()) list.add(map(rs));
        }catch(SQLException e){e.printStackTrace();}
        return list;
    }
    public boolean updateMenuItem(MenuItem m){
        String sql="UPDATE menu_items SET item_name=?,description=?,price=?,is_vegetarian=?,discount_percentage=?,is_available=? WHERE item_id=?";
        try(PreparedStatement ps=conn().prepareStatement(sql)){
            ps.setString(1,m.getItemName()); ps.setString(2,m.getDescription());
            ps.setDouble(3,m.getPrice()); ps.setBoolean(4,m.isVegetarian());
            ps.setDouble(5,m.getDiscountPercentage()); ps.setBoolean(6,m.isAvailable());
            ps.setInt(7,m.getItemId()); return ps.executeUpdate()>0;
        }catch(SQLException e){e.printStackTrace();return false;}
    }
    public boolean deleteMenuItem(int id){
        try(PreparedStatement ps=conn().prepareStatement("DELETE FROM menu_items WHERE item_id=?")){
            ps.setInt(1,id); return ps.executeUpdate()>0;
        }catch(SQLException e){e.printStackTrace();return false;}
    }
    public boolean updateItemAvailability(int id,boolean available){
        try(PreparedStatement ps=conn().prepareStatement("UPDATE menu_items SET is_available=? WHERE item_id=?")){
            ps.setBoolean(1,available); ps.setInt(2,id); return ps.executeUpdate()>0;
        }catch(SQLException e){e.printStackTrace();return false;}
    }
}
