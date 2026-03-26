package com.app.MAIN;
import com.app.DAOIMPL.*; import com.app.MODEL.*; import com.app.UTILITY.SessionUtil;
import javax.servlet.*; import javax.servlet.http.*; import java.io.*;
import java.util.List;
public class OrderServlet extends HttpServlet {
    protected void doGet(HttpServletRequest req,HttpServletResponse res) throws ServletException,IOException {
        if(!SessionUtil.isUserLoggedIn(req)){res.sendRedirect(req.getContextPath()+"/LoginServlet");return;}
        String action=req.getParameter("action");
        int userId=SessionUtil.getUserId(req);
        if("history".equals(action)){
            req.setAttribute("orders",new OrderDAOImpl().getOrdersByUser(userId));
            req.getRequestDispatcher("/jsp/my-orders.jsp").forward(req,res);
        } else if("track".equals(action)){
            int orderId=Integer.parseInt(req.getParameter("orderId"));
            req.setAttribute("order",new OrderDAOImpl().getOrderById(orderId));
            req.setAttribute("tracking",new DeliveryTrackingDAOImpl().getLatestTracking(orderId));
            req.setAttribute("trackingHistory",new DeliveryTrackingDAOImpl().getTrackingHistory(orderId));
            req.getRequestDispatcher("/jsp/order-tracking.jsp").forward(req,res);
        } else if("confirm".equals(action)){
            int orderId=Integer.parseInt(req.getParameter("orderId"));
            req.setAttribute("order",new OrderDAOImpl().getOrderById(orderId));
            req.getRequestDispatcher("/jsp/order-confirmation.jsp").forward(req,res);
        } else {
            int cartId=SessionUtil.getCartId(req);
            CartDAOImpl cd=new CartDAOImpl();
            req.setAttribute("cartItems",cd.getCartItems(cartId));
            req.setAttribute("cartTotal",cd.getCartTotal(cartId));
            req.setAttribute("user",SessionUtil.getLoggedInUser(req));
            req.getRequestDispatcher("/jsp/checkout.jsp").forward(req,res);
        }
    }
    protected void doPost(HttpServletRequest req,HttpServletResponse res) throws ServletException,IOException {
        if(!SessionUtil.isUserLoggedIn(req)){res.sendRedirect(req.getContextPath()+"/LoginServlet");return;}
        int userId=SessionUtil.getUserId(req); int cartId=SessionUtil.getCartId(req);
        CartDAOImpl cd=new CartDAOImpl(); OrderDAOImpl od=new OrderDAOImpl();
        List<CartItem> items=cd.getCartItems(cartId);
        double total=cd.getCartTotal(cartId);
        double delivery=total>=500?0:40; double tax=total*0.05; double final_=total+delivery+tax;
        String address=req.getParameter("deliveryAddress");
        String payment=req.getParameter("paymentMethod");
        int restaurantId=Integer.parseInt(req.getParameter("restaurantId"));
        Order o=new Order(); o.setUserId(userId); o.setRestaurantId(restaurantId);
        o.setDeliveryAddress(address); o.setPaymentMethod(payment);
        o.setTotalAmount(total); o.setDeliveryCharge(delivery);
        o.setTaxAmount(tax); o.setFinalAmount(final_);
        int orderId=od.createOrder(o);
        if(orderId>0){
            for(CartItem ci:items){
                OrderItem oi=new OrderItem(); oi.setOrderId(orderId);
                oi.setItemId(ci.getItemId()); oi.setQuantity(ci.getQuantity());
                oi.setPrice(ci.getPrice()); oi.setSubtotal(ci.getSubtotal());
                if(ci.getMenuItem()!=null) oi.setItemName(ci.getMenuItem().getItemName());
                try{
                    java.sql.PreparedStatement ps=com.app.UTILITY.DBConnection.getConnection().prepareStatement("INSERT INTO order_items(order_id,item_id,item_name,quantity,price,subtotal) VALUES(?,?,?,?,?,?)");
                    ps.setInt(1,orderId); ps.setInt(2,oi.getItemId()); ps.setString(3,oi.getItemName());
                    ps.setInt(4,oi.getQuantity()); ps.setDouble(5,oi.getPrice()); ps.setDouble(6,oi.getSubtotal());
                    ps.executeUpdate();
                }catch(Exception e){e.printStackTrace();}
            }
            DeliveryTracking dt=new DeliveryTracking(); dt.setOrderId(orderId);
            dt.setStatus("ORDER_PLACED"); dt.setLocation("Restaurant"); dt.setEstimatedTime(45);
            dt.setNotes("Order placed successfully");
            new DeliveryTrackingDAOImpl().createTracking(dt);
            cd.clearCart(cartId);
            res.sendRedirect(req.getContextPath()+"/OrderServlet?action=confirm&orderId="+orderId);
        } else {
            req.setAttribute("error","Order placement failed"); doGet(req,res);
        }
    }
}
