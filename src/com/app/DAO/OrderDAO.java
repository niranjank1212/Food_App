package com.app.DAO;
import com.app.MODEL.Order; import java.util.List;
public interface OrderDAO {
    int createOrder(Order o);
    Order getOrderById(int id);
    List<Order> getOrdersByUser(int userId);
    List<Order> getAllOrders();
    boolean updateOrderStatus(int id,String status);
    boolean updatePaymentStatus(int id,String status);
    boolean cancelOrder(int id);
    List<Order> getRecentOrders(int limit);
}
