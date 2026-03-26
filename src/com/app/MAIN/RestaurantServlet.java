package com.app.MAIN;
import com.app.DAOIMPL.*; import com.app.UTILITY.SessionUtil;
import javax.servlet.*; import javax.servlet.http.*; import java.io.*;
public class RestaurantServlet extends HttpServlet {
    protected void doGet(HttpServletRequest req,HttpServletResponse res) throws ServletException,IOException {
        if(!SessionUtil.isUserLoggedIn(req)){res.sendRedirect(req.getContextPath()+"/LoginServlet");return;}
        String search=req.getParameter("search");
        RestaurantDAOImpl dao=new RestaurantDAOImpl();
        if(search!=null&&!search.trim().isEmpty())
            req.setAttribute("restaurants",dao.searchRestaurants(search));
        else
            req.setAttribute("restaurants",dao.getActiveRestaurants());
        req.getRequestDispatcher("/jsp/restaurants.jsp").forward(req,res);
    }
}
