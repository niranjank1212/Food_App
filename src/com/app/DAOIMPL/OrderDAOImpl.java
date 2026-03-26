package com.app.DAOIMPL;
import com.app.DAO.OrderDAO; import com.app.MODEL.*; import com.app.UTILITY.DBConnection;
import java.sql.*; import java.util.*;
public class OrderDAOImpl implements OrderDAO {
    private Connection conn(){return DBConnection.getConnection();}
    private Order map(ResultSet rs) throws SQLException {
        Order o=new Order();
        o.setOrderId(rs.getInt("order_id")); o.setUserId(rs.getInt("user_id"));
        o.setRestaurantId(rs.getInt("restaurant_id")); o.setOrderStatus(rs.getString("order_status"));
        o.setTotalAmount(rs.getDouble("total_amount")); o.setDeliveryAddress(rs.getString("delivery_address"));
        o.setDeliveryCharge(rs.getDouble("delivery_charge")); o.setTaxAmount(rs.getDouble("tax_amount"));
        o.setDiscountAmount(rs.getDouble("discount_amount")); o.setFinalAmount(rs.getDouble("final_amount"));
        o.setPaymentMethod(rs.getString("payment_method")); o.setPaymentStatus(rs.getString("payment_status"));
        o.setOrderDate(rs.getTimestamp("order_date")); return o;
    }
    public int createOrder(Order o){
        String sql="INSERT INTO orders(user_id,restaurant_id,total_amount,delivery_address,delivery_charge,tax_amount,discount_amount,final_amount,payment_method,order_status,payment_status) VALUES(?,?,?,?,?,?,?,?,?,'PENDING','PENDING')";
        try(PreparedStatement ps=conn().prepareStatement(sql,Statement.RETURN_GENERATED_KEYS)){
            ps.setInt(1,o.getUserId()); ps.setInt(2,o.getRestaurantId());
            ps.setDouble(3,o.getTotalAmount()); ps.setString(4,o.getDeliveryAddress());
            ps.setDouble(5,o.getDeliveryCharge()); ps.setDouble(6,o.getTaxAmount());
            ps.setDouble(7,o.getDiscountAmount()); ps.setDouble(8,o.getFinalAmount());
            ps.setString(9,o.getPaymentMethod()); ps.executeUpdate();
            ResultSet rs=ps.getGeneratedKeys(); if(rs.next()) return rs.getInt(1);
        }catch(SQLException e){e.printStackTrace();}
        return 0;
    }
    public Order getOrderById(int id){
        try(PreparedStatement ps=conn().prepareStatement("SELECT * FROM orders WHERE order_id=?")){
            ps.setInt(1,id); ResultSet rs=ps.executeQuery(); if(rs.next()) return map(rs);
        }catch(SQLException e){e.printStackTrace();}
        return null;
    }
    public List<Order> getOrdersByUser(int userId){
        List<Order> list=new ArrayList<>();
        try(PreparedStatement ps=conn().prepareStatement("SELECT * FROM orders WHERE user_id=? ORDER BY order_date DESC")){
            ps.setInt(1,userId); ResultSet rs=ps.executeQuery(); while(rs.next()) list.add(map(rs));
        }catch(SQLException e){e.printStackTrace();}
        return list;
    }
    public List<Order> getAllOrders(){
        List<Order> list=new ArrayList<>();
        try(Statement st=conn().createStatement();ResultSet rs=st.executeQuery("SELECT * FROM orders ORDER BY order_date DESC")){
            while(rs.next()) list.add(map(rs));
        }catch(SQLException e){e.printStackTrace();}
        return list;
    }
    public boolean updateOrderStatus(int id,String status){
        try(PreparedStatement ps=conn().prepareStatement("UPDATE orders SET order_status=? WHERE order_id=?")){
            ps.setString(1,status); ps.setInt(2,id); return ps.executeUpdate()>0;
        }catch(SQLException e){e.printStackTrace();return false;}
    }
    public boolean updatePaymentStatus(int id,String status){
        try(PreparedStatement ps=conn().prepareStatement("UPDATE orders SET payment_status=? WHERE order_id=?")){
            ps.setString(1,status); ps.setInt(2,id); return ps.executeUpdate()>0;
        }catch(SQLException e){e.printStackTrace();return false;}
    }
    public boolean cancelOrder(int id){
        try(PreparedStatement ps=conn().prepareStatement("UPDATE orders SET order_status='CANCELLED' WHERE order_id=?")){
            ps.setInt(1,id); return ps.executeUpdate()>0;
        }catch(SQLException e){e.printStackTrace();return false;}
    }
    public List<Order> getRecentOrders(int limit){
        List<Order> list=new ArrayList<>();
        try(PreparedStatement ps=conn().prepareStatement("SELECT * FROM orders ORDER BY order_date DESC LIMIT ?")){
            ps.setInt(1,limit); ResultSet rs=ps.executeQuery(); while(rs.next()) list.add(map(rs));
        }catch(SQLException e){e.printStackTrace();}
        return list;
    }
}
