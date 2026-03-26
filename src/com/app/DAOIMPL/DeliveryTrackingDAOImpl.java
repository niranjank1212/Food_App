package com.app.DAOIMPL;
import com.app.DAO.DeliveryTrackingDAO; import com.app.MODEL.DeliveryTracking;
import com.app.UTILITY.DBConnection; import java.sql.*; import java.util.*;
public class DeliveryTrackingDAOImpl implements DeliveryTrackingDAO {
    private Connection conn(){return DBConnection.getConnection();}
    private DeliveryTracking map(ResultSet rs) throws SQLException {
        DeliveryTracking t=new DeliveryTracking();
        t.setTrackingId(rs.getInt("tracking_id")); t.setOrderId(rs.getInt("order_id"));
        t.setStatus(rs.getString("status")); t.setLocation(rs.getString("location"));
        t.setEstimatedTime(rs.getInt("estimated_time")); t.setNotes(rs.getString("notes"));
        t.setUpdatedAt(rs.getTimestamp("updated_at")); return t;
    }
    public int createTracking(DeliveryTracking t){
        try(PreparedStatement ps=conn().prepareStatement("INSERT INTO delivery_tracking(order_id,status,location,estimated_time,notes) VALUES(?,?,?,?,?)",Statement.RETURN_GENERATED_KEYS)){
            ps.setInt(1,t.getOrderId()); ps.setString(2,t.getStatus());
            ps.setString(3,t.getLocation()); ps.setInt(4,t.getEstimatedTime());
            ps.setString(5,t.getNotes()); ps.executeUpdate();
            ResultSet rs=ps.getGeneratedKeys(); if(rs.next()) return rs.getInt(1);
        }catch(SQLException e){e.printStackTrace();}
        return 0;
    }
    public DeliveryTracking getLatestTracking(int orderId){
        try(PreparedStatement ps=conn().prepareStatement("SELECT * FROM delivery_tracking WHERE order_id=? ORDER BY updated_at DESC LIMIT 1")){
            ps.setInt(1,orderId); ResultSet rs=ps.executeQuery(); if(rs.next()) return map(rs);
        }catch(SQLException e){e.printStackTrace();}
        return null;
    }
    public List<DeliveryTracking> getTrackingHistory(int orderId){
        List<DeliveryTracking> list=new ArrayList<>();
        try(PreparedStatement ps=conn().prepareStatement("SELECT * FROM delivery_tracking WHERE order_id=? ORDER BY updated_at DESC")){
            ps.setInt(1,orderId); ResultSet rs=ps.executeQuery(); while(rs.next()) list.add(map(rs));
        }catch(SQLException e){e.printStackTrace();}
        return list;
    }
    public boolean updateTracking(DeliveryTracking t){
        try(PreparedStatement ps=conn().prepareStatement("UPDATE delivery_tracking SET status=?,location=?,estimated_time=?,notes=? WHERE tracking_id=?")){
            ps.setString(1,t.getStatus()); ps.setString(2,t.getLocation());
            ps.setInt(3,t.getEstimatedTime()); ps.setString(4,t.getNotes()); ps.setInt(5,t.getTrackingId());
            return ps.executeUpdate()>0;
        }catch(SQLException e){e.printStackTrace();return false;}
    }
}
