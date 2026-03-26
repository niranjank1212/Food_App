package com.app.MAIN;
import com.app.DAOIMPL.*; import com.app.UTILITY.SessionUtil;
import javax.servlet.*; import javax.servlet.http.*; import java.io.*;
public class MenuServlet extends HttpServlet {
    protected void doGet(HttpServletRequest req,HttpServletResponse res) throws ServletException,IOException {
        if(!SessionUtil.isUserLoggedIn(req)){res.sendRedirect(req.getContextPath()+"/LoginServlet");return;}
        int rid=Integer.parseInt(req.getParameter("restaurantId"));
        req.setAttribute("restaurant",new RestaurantDAOImpl().getRestaurantById(rid));
        req.setAttribute("menuItems",new MenuItemDAOImpl().getAvailableMenuItemsByRestaurant(rid));
        req.setAttribute("categories",new CategoryDAOImpl().getActiveCategories());
        req.getRequestDispatcher("/jsp/menu.jsp").forward(req,res);
    }
}
