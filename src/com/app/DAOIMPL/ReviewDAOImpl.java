package com.app.DAOIMPL;
import com.app.DAO.ReviewDAO; import com.app.MODEL.Review;
import com.app.UTILITY.DBConnection; import java.sql.*; import java.util.*;
public class ReviewDAOImpl implements ReviewDAO {
    private Connection conn(){return DBConnection.getConnection();}
    private Review map(ResultSet rs) throws SQLException {
        Review r=new Review();
        r.setReviewId(rs.getInt("review_id")); r.setUserId(rs.getInt("user_id"));
        r.setRestaurantId(rs.getInt("restaurant_id")); r.setOrderId(rs.getInt("order_id"));
        r.setRating(rs.getInt("rating")); r.setReviewText(rs.getString("review_text"));
        r.setCreatedAt(rs.getTimestamp("created_at")); return r;
    }
    public boolean addReview(Review r){
        try(PreparedStatement ps=conn().prepareStatement("INSERT INTO reviews(user_id,restaurant_id,order_id,rating,review_text) VALUES(?,?,?,?,?)")){
            ps.setInt(1,r.getUserId()); ps.setInt(2,r.getRestaurantId());
            ps.setInt(3,r.getOrderId()); ps.setInt(4,r.getRating()); ps.setString(5,r.getReviewText());
            return ps.executeUpdate()>0;
        }catch(SQLException e){e.printStackTrace();return false;}
    }
    public List<Review> getReviewsByRestaurant(int rid){
        List<Review> list=new ArrayList<>();
        try(PreparedStatement ps=conn().prepareStatement("SELECT * FROM reviews WHERE restaurant_id=? ORDER BY created_at DESC")){
            ps.setInt(1,rid); ResultSet rs=ps.executeQuery(); while(rs.next()) list.add(map(rs));
        }catch(SQLException e){e.printStackTrace();}
        return list;
    }
    public List<Review> getReviewsByUser(int uid){
        List<Review> list=new ArrayList<>();
        try(PreparedStatement ps=conn().prepareStatement("SELECT * FROM reviews WHERE user_id=? ORDER BY created_at DESC")){
            ps.setInt(1,uid); ResultSet rs=ps.executeQuery(); while(rs.next()) list.add(map(rs));
        }catch(SQLException e){e.printStackTrace();}
        return list;
    }
    public boolean deleteReview(int id){
        try(PreparedStatement ps=conn().prepareStatement("DELETE FROM reviews WHERE review_id=?")){
            ps.setInt(1,id); return ps.executeUpdate()>0;
        }catch(SQLException e){e.printStackTrace();return false;}
    }
    public double getAverageRating(int rid){
        try(PreparedStatement ps=conn().prepareStatement("SELECT AVG(rating) FROM reviews WHERE restaurant_id=?")){
            ps.setInt(1,rid); ResultSet rs=ps.executeQuery(); if(rs.next()) return rs.getDouble(1);
        }catch(SQLException e){e.printStackTrace();}
        return 0.0;
    }
    public boolean hasUserReviewedOrder(int uid,int oid){
        try(PreparedStatement ps=conn().prepareStatement("SELECT review_id FROM reviews WHERE user_id=? AND order_id=?")){
            ps.setInt(1,uid); ps.setInt(2,oid); return ps.executeQuery().next();
        }catch(SQLException e){e.printStackTrace();return false;}
    }
}
