package com.app.MAIN;
import com.app.DAOIMPL.*; import com.app.MODEL.*; import com.app.UTILITY.*;
import javax.servlet.*; import javax.servlet.http.*; import java.io.*;
public class RegisterServlet extends HttpServlet {
    protected void doGet(HttpServletRequest req,HttpServletResponse res) throws ServletException,IOException {
        req.getRequestDispatcher("/jsp/register.jsp").forward(req,res);
    }
    protected void doPost(HttpServletRequest req,HttpServletResponse res) throws ServletException,IOException {
        String username=req.getParameter("username");
        String email=req.getParameter("email");
        String password=req.getParameter("password");
        String fullName=req.getParameter("fullName");
        String phone=req.getParameter("phone");
        String address=req.getParameter("address");
        String city=req.getParameter("city");
        String pincode=req.getParameter("pincode");
        if(ValidationUtil.isNullOrEmpty(username)||ValidationUtil.isNullOrEmpty(email)||ValidationUtil.isNullOrEmpty(password)){
            req.setAttribute("error","All fields are required");
            req.getRequestDispatcher("/jsp/register.jsp").forward(req,res); return;
        }
        UserDAOImpl dao=new UserDAOImpl();
        if(dao.getUserByUsername(username)!=null){
            req.setAttribute("error","Username already exists");
            req.getRequestDispatcher("/jsp/register.jsp").forward(req,res); return;
        }
        if(dao.getUserByEmail(email)!=null){
            req.setAttribute("error","Email already registered");
            req.getRequestDispatcher("/jsp/register.jsp").forward(req,res); return;
        }
        User u=new User(); u.setUsername(username); u.setEmail(email); u.setPassword(password);
        u.setFullName(fullName); u.setPhone(phone); u.setAddress(address); u.setCity(city); u.setPincode(pincode);
        if(dao.registerUser(u)){res.sendRedirect(req.getContextPath()+"/LoginServlet?success=registered");}
        else{req.setAttribute("error","Registration failed. Try again.");req.getRequestDispatcher("/jsp/register.jsp").forward(req,res);}
    }
}
