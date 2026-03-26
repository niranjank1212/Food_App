package com.app.DAOIMPL;
import com.app.DAO.RestaurantDAO; import com.app.MODEL.Restaurant;
import com.app.UTILITY.DBConnection; import java.sql.*; import java.util.*;
public class RestaurantDAOImpl implements RestaurantDAO {
    private Connection conn(){return DBConnection.getConnection();}
    private Restaurant map(ResultSet rs) throws SQLException {
        Restaurant r=new Restaurant();
        r.setRestaurantId(rs.getInt("restaurant_id")); r.setName(rs.getString("name"));
        r.setDescription(rs.getString("description")); r.setCuisineType(rs.getString("cuisine_type"));
        r.setAddress(rs.getString("address")); r.setCity(rs.getString("city"));
        r.setPincode(rs.getString("pincode")); r.setPhone(rs.getString("phone"));
        r.setEmail(rs.getString("email")); r.setImageUrl(rs.getString("image_url"));
        r.setRating(rs.getDouble("rating")); r.setDeliveryTime(rs.getString("delivery_time"));
        r.setActive(rs.getBoolean("is_active")); r.setOpeningTime(rs.getTime("opening_time"));
        r.setClosingTime(rs.getTime("closing_time")); r.setCreatedAt(rs.getTimestamp("created_at"));
        return r;
    }
    public boolean addRestaurant(Restaurant r){
        String sql="INSERT INTO restaurants(name,description,cuisine_type,address,city,pincode,phone,email,delivery_time,opening_time,closing_time) VALUES(?,?,?,?,?,?,?,?,?,?,?)";
        try(PreparedStatement ps=conn().prepareStatement(sql)){
            ps.setString(1,r.getName()); ps.setString(2,r.getDescription());
            ps.setString(3,r.getCuisineType()); ps.setString(4,r.getAddress());
            ps.setString(5,r.getCity()); ps.setString(6,r.getPincode());
            ps.setString(7,r.getPhone()); ps.setString(8,r.getEmail());
            ps.setString(9,r.getDeliveryTime()); ps.setTime(10,r.getOpeningTime());
            ps.setTime(11,r.getClosingTime()); return ps.executeUpdate()>0;
        }catch(SQLException e){e.printStackTrace();return false;}
    }
    public Restaurant getRestaurantById(int id){
        try(PreparedStatement ps=conn().prepareStatement("SELECT * FROM restaurants WHERE restaurant_id=?")){
            ps.setInt(1,id); ResultSet rs=ps.executeQuery(); if(rs.next()) return map(rs);
        }catch(SQLException e){e.printStackTrace();}
        return null;
    }
    public List<Restaurant> getAllRestaurants(){
        List<Restaurant> list=new ArrayList<>();
        try(Statement st=conn().createStatement();ResultSet rs=st.executeQuery("SELECT * FROM restaurants ORDER BY name")){
            while(rs.next()) list.add(map(rs));
        }catch(SQLException e){e.printStackTrace();}
        return list;
    }
    public List<Restaurant> getActiveRestaurants(){
        List<Restaurant> list=new ArrayList<>();
        try(Statement st=conn().createStatement();ResultSet rs=st.executeQuery("SELECT * FROM restaurants WHERE is_active=TRUE ORDER BY rating DESC")){
            while(rs.next()) list.add(map(rs));
        }catch(SQLException e){e.printStackTrace();}
        return list;
    }
    public List<Restaurant> searchRestaurants(String term){
        List<Restaurant> list=new ArrayList<>();
        try(PreparedStatement ps=conn().prepareStatement("SELECT * FROM restaurants WHERE is_active=TRUE AND (name LIKE ? OR cuisine_type LIKE ?)")){
            String t="%"+term+"%"; ps.setString(1,t); ps.setString(2,t);
            ResultSet rs=ps.executeQuery(); while(rs.next()) list.add(map(rs));
        }catch(SQLException e){e.printStackTrace();}
        return list;
    }
    public boolean updateRestaurant(Restaurant r){
        String sql="UPDATE restaurants SET name=?,description=?,cuisine_type=?,address=?,city=?,pincode=?,phone=?,email=?,delivery_time=? WHERE restaurant_id=?";
        try(PreparedStatement ps=conn().prepareStatement(sql)){
            ps.setString(1,r.getName()); ps.setString(2,r.getDescription());
            ps.setString(3,r.getCuisineType()); ps.setString(4,r.getAddress());
            ps.setString(5,r.getCity()); ps.setString(6,r.getPincode());
            ps.setString(7,r.getPhone()); ps.setString(8,r.getEmail());
            ps.setString(9,r.getDeliveryTime()); ps.setInt(10,r.getRestaurantId());
            return ps.executeUpdate()>0;
        }catch(SQLException e){e.printStackTrace();return false;}
    }
    public boolean deleteRestaurant(int id){
        try(PreparedStatement ps=conn().prepareStatement("DELETE FROM restaurants WHERE restaurant_id=?")){
            ps.setInt(1,id); return ps.executeUpdate()>0;
        }catch(SQLException e){e.printStackTrace();return false;}
    }
    public boolean updateRestaurantStatus(int id,boolean active){
        try(PreparedStatement ps=conn().prepareStatement("UPDATE restaurants SET is_active=? WHERE restaurant_id=?")){
            ps.setBoolean(1,active); ps.setInt(2,id); return ps.executeUpdate()>0;
        }catch(SQLException e){e.printStackTrace();return false;}
    }
    public boolean updateRestaurantRating(int id,double rating){
        try(PreparedStatement ps=conn().prepareStatement("UPDATE restaurants SET rating=? WHERE restaurant_id=?")){
            ps.setDouble(1,rating); ps.setInt(2,id); return ps.executeUpdate()>0;
        }catch(SQLException e){e.printStackTrace();return false;}
    }
}
