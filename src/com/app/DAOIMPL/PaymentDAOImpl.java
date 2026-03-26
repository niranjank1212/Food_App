package com.app.DAOIMPL;
import com.app.DAO.PaymentDAO; import com.app.MODEL.Payment;
import com.app.UTILITY.DBConnection; import java.sql.*; import java.util.*;
public class PaymentDAOImpl implements PaymentDAO {
    private Connection conn(){return DBConnection.getConnection();}
    private Payment map(ResultSet rs) throws SQLException {
        Payment p=new Payment();
        p.setPaymentId(rs.getInt("payment_id")); p.setOrderId(rs.getInt("order_id"));
        p.setPaymentMethod(rs.getString("payment_method")); p.setPaymentStatus(rs.getString("payment_status"));
        p.setTransactionId(rs.getString("transaction_id")); p.setAmount(rs.getDouble("amount"));
        p.setPaymentDate(rs.getTimestamp("payment_date")); return p;
    }
    public int createPayment(Payment p){
        try(PreparedStatement ps=conn().prepareStatement("INSERT INTO payments(order_id,payment_method,payment_status,amount) VALUES(?,?,?,?)",Statement.RETURN_GENERATED_KEYS)){
            ps.setInt(1,p.getOrderId()); ps.setString(2,p.getPaymentMethod());
            ps.setString(3,"PENDING"); ps.setDouble(4,p.getAmount()); ps.executeUpdate();
            ResultSet rs=ps.getGeneratedKeys(); if(rs.next()) return rs.getInt(1);
        }catch(SQLException e){e.printStackTrace();}
        return 0;
    }
    public Payment getPaymentById(int id){
        try(PreparedStatement ps=conn().prepareStatement("SELECT * FROM payments WHERE payment_id=?")){
            ps.setInt(1,id); ResultSet rs=ps.executeQuery(); if(rs.next()) return map(rs);
        }catch(SQLException e){e.printStackTrace();}
        return null;
    }
    public Payment getPaymentByOrderId(int orderId){
        try(PreparedStatement ps=conn().prepareStatement("SELECT * FROM payments WHERE order_id=?")){
            ps.setInt(1,orderId); ResultSet rs=ps.executeQuery(); if(rs.next()) return map(rs);
        }catch(SQLException e){e.printStackTrace();}
        return null;
    }
    public boolean updatePaymentStatus(int id,String status){
        try(PreparedStatement ps=conn().prepareStatement("UPDATE payments SET payment_status=? WHERE payment_id=?")){
            ps.setString(1,status); ps.setInt(2,id); return ps.executeUpdate()>0;
        }catch(SQLException e){e.printStackTrace();return false;}
    }
    public boolean updatePaymentTransaction(int id,String txnId,String status){
        try(PreparedStatement ps=conn().prepareStatement("UPDATE payments SET transaction_id=?,payment_status=? WHERE payment_id=?")){
            ps.setString(1,txnId); ps.setString(2,status); ps.setInt(3,id); return ps.executeUpdate()>0;
        }catch(SQLException e){e.printStackTrace();return false;}
    }
    public List<Payment> getAllPayments(){
        List<Payment> list=new ArrayList<>();
        try(Statement st=conn().createStatement();ResultSet rs=st.executeQuery("SELECT * FROM payments ORDER BY payment_date DESC")){
            while(rs.next()) list.add(map(rs));
        }catch(SQLException e){e.printStackTrace();}
        return list;
    }
}
