package com.app.MAIN;
import com.app.DAOIMPL.*; import com.app.MODEL.*; import com.app.UTILITY.SessionUtil;
import javax.servlet.*; import javax.servlet.http.*; import java.io.*;

public class LoginServlet extends HttpServlet {
    protected void doGet(HttpServletRequest req,HttpServletResponse res) throws ServletException,IOException {
        req.getRequestDispatcher("/jsp/login.jsp").forward(req,res);
    }
    protected void doPost(HttpServletRequest req,HttpServletResponse res) throws ServletException,IOException {
        String username=req.getParameter("username");
        String password=req.getParameter("password");
        String role=req.getParameter("role");

        if("admin".equals(role)){
            Admin a=new AdminDAOImpl().loginAdmin(username,password);
            if(a!=null){
                SessionUtil.setAdminSession(req,a);
                res.sendRedirect(req.getContextPath()+"/AdminServlet");
            } else {
                req.setAttribute("error","Invalid admin credentials");
                req.getRequestDispatcher("/jsp/login.jsp").forward(req,res);
            }
        } else {
            User u=new UserDAOImpl().loginUser(username,password);
            if(u!=null){
                // Important: Set both session keys to be safe
                req.getSession().setAttribute("loggedUser", u);
                SessionUtil.setUserSession(req,u);
                
                CartDAOImpl cd=new CartDAOImpl(); 
                Cart c=cd.getCartByUserId(u.getUserId());
                if(c==null){
                    int cid=cd.createCart(u.getUserId());
                    SessionUtil.setCartId(req,cid);
                } else {
                    SessionUtil.setCartId(req,c.getCartId());
                }
                res.sendRedirect(req.getContextPath()+"/RestaurantServlet");
            } else {
                req.setAttribute("error","Invalid username or password");
                req.getRequestDispatcher("/jsp/login.jsp").forward(req,res);
            }
        }
    }
}