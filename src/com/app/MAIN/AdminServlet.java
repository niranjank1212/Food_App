package com.app.MAIN;
import com.app.DAOIMPL.*; import com.app.UTILITY.SessionUtil;
import javax.servlet.*; import javax.servlet.http.*; import java.io.*;
public class AdminServlet extends HttpServlet {
    protected void doGet(HttpServletRequest req,HttpServletResponse res) throws ServletException,IOException {
        if(!SessionUtil.isAdminLoggedIn(req)){res.sendRedirect(req.getContextPath()+"/LoginServlet");return;}
        String action=req.getParameter("action");
        if("restaurants".equals(action)){
            req.setAttribute("restaurants",new RestaurantDAOImpl().getAllRestaurants());
            req.getRequestDispatcher("/jsp/admin/manage-restaurants.jsp").forward(req,res);
        } else if("orders".equals(action)){
            req.setAttribute("orders",new OrderDAOImpl().getAllOrders());
            req.getRequestDispatcher("/jsp/admin/manage-orders.jsp").forward(req,res);
        } else if("users".equals(action)){
            req.setAttribute("users",new UserDAOImpl().getAllUsers());
            req.getRequestDispatcher("/jsp/admin/manage-users.jsp").forward(req,res);
        } else if("menu".equals(action)){
            req.setAttribute("restaurants",new RestaurantDAOImpl().getAllRestaurants());
            req.setAttribute("categories",new CategoryDAOImpl().getAllCategories());
            if(req.getParameter("restaurantId")!=null){
                int rid=Integer.parseInt(req.getParameter("restaurantId"));
                req.setAttribute("menuItems",new MenuItemDAOImpl().getMenuItemsByRestaurant(rid));
                req.setAttribute("selectedRestaurantId",rid);
            }
            req.getRequestDispatcher("/jsp/admin/manage-menu.jsp").forward(req,res);
        } else if("updateOrderStatus".equals(action)){
            new OrderDAOImpl().updateOrderStatus(Integer.parseInt(req.getParameter("orderId")),req.getParameter("status"));
            res.sendRedirect(req.getContextPath()+"/AdminServlet?action=orders");
        } else if("toggleRestaurant".equals(action)){
            int rid=Integer.parseInt(req.getParameter("restaurantId"));
            boolean active="true".equals(req.getParameter("active"));
            new RestaurantDAOImpl().updateRestaurantStatus(rid,active);
            res.sendRedirect(req.getContextPath()+"/AdminServlet?action=restaurants");
        } else if("toggleUser".equals(action)){
            int uid=Integer.parseInt(req.getParameter("userId"));
            boolean active="true".equals(req.getParameter("active"));
            new UserDAOImpl().updateUserStatus(uid,active);
            res.sendRedirect(req.getContextPath()+"/AdminServlet?action=users");
        } else {
            req.setAttribute("totalOrders",new OrderDAOImpl().getAllOrders().size());
            req.setAttribute("totalUsers",new UserDAOImpl().getAllUsers().size());
            req.setAttribute("totalRestaurants",new RestaurantDAOImpl().getAllRestaurants().size());
            req.setAttribute("recentOrders",new OrderDAOImpl().getRecentOrders(10));
            req.getRequestDispatcher("/jsp/admin/dashboard.jsp").forward(req,res);
        }
    }
    protected void doPost(HttpServletRequest req,HttpServletResponse res) throws ServletException,IOException {
        doGet(req,res);
    }
}
