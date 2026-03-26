//package com.app.MAIN;
//import com.app.DAOIMPL.*; import com.app.MODEL.*; import com.app.UTILITY.SessionUtil;
//import javax.servlet.*; import javax.servlet.http.*; import java.io.*;
//public class ProfileServlet extends HttpServlet {
//    protected void doGet(HttpServletRequest req,HttpServletResponse res) throws ServletException,IOException {
//        if(!SessionUtil.isUserLoggedIn(req)){res.sendRedirect(req.getContextPath()+"/LoginServlet");return;}
//        req.setAttribute("user",SessionUtil.getLoggedInUser(req));
//        req.getRequestDispatcher("/jsp/profile.jsp").forward(req,res);
//    }
//    protected void doPost(HttpServletRequest req,HttpServletResponse res) throws ServletException,IOException {
//        if(!SessionUtil.isUserLoggedIn(req)){res.sendRedirect(req.getContextPath()+"/LoginServlet");return;}
//        User u=SessionUtil.getLoggedInUser(req);
//        u.setFullName(req.getParameter("fullName")); u.setPhone(req.getParameter("phone"));
//        u.setAddress(req.getParameter("address")); u.setCity(req.getParameter("city")); u.setPincode(req.getParameter("pincode"));
//        if(new UserDAOImpl().updateUser(u)){
//            SessionUtil.setUserSession(req,u);
//            req.setAttribute("success","Profile updated!");
//        } else { req.setAttribute("error","Update failed"); }
//        req.getRequestDispatcher("/jsp/profile.jsp").forward(req,res);
//    }
//}


//package com.app.MAIN;
//
//import com.app.MODEL.User;
//import com.app.DAOIMPL.UserDAOImpl;
//import javax.servlet.*;
//import javax.servlet.http.*;
//import java.io.IOException;
//
//public class ProfileServlet extends HttpServlet {
//    private final UserDAOImpl userDAO = new UserDAOImpl();
//
//    @Override
//    protected void doGet(HttpServletRequest request, HttpServletResponse response)
//            throws ServletException, IOException {
//
//        HttpSession session = request.getSession(false);
//        if (session == null || session.getAttribute("loggedUser") == null) {
//            response.sendRedirect(request.getContextPath() + "/login.jsp");
//            return;
//        }
//
//        User user = (User) session.getAttribute("loggedUser");
//        request.setAttribute("user", user);
//        request.getRequestDispatcher("/jsp/profile.jsp").forward(request, response);
//    }
//
//    @Override
//    protected void doPost(HttpServletRequest request, HttpServletResponse response)
//            throws ServletException, IOException {
//
//        HttpSession session = request.getSession(false);
//        if (session == null || session.getAttribute("loggedUser") == null) {
//            response.sendRedirect(request.getContextPath() + "/login.jsp");
//            return;
//        }
//
//        User user = (User) session.getAttribute("loggedUser");
//
//        user.setFullName(request.getParameter("fullName"));
//        user.setPhone(request.getParameter("phone"));
//        user.setAddress(request.getParameter("address"));
//        user.setEmail(request.getParameter("email"));
//
//        boolean updated = userDAO.updateUser(user);
//
//        if (updated) {
//            session.setAttribute("loggedUser", user);
//            request.setAttribute("user", user);
//            request.setAttribute("message", "Profile updated successfully!");
//        } else {
//            request.setAttribute("error", "Unable to update profile right now. Please try again later.");
//        }
//
//        request.getRequestDispatcher("/jsp/profile.jsp").forward(request, response);
//    }
//}



package com.app.MAIN;
import com.app.MODEL.User;
import com.app.DAOIMPL.UserDAOImpl;
import javax.servlet.*;
import javax.servlet.http.*;
import java.io.IOException;

public class ProfileServlet extends HttpServlet {
    private final UserDAOImpl userDAO = new UserDAOImpl();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("loggedUser") == null) {
            response.sendRedirect(request.getContextPath() + "/jsp/login.jsp");
            return;
        }
        User user = (User) session.getAttribute("loggedUser");
        request.setAttribute("user", user); // This matches your profile.jsp
        request.getRequestDispatcher("/jsp/profile.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("loggedUser") == null) {
            response.sendRedirect(request.getContextPath() + "/jsp/login.jsp");
            return;
        }

        User user = (User) session.getAttribute("loggedUser");
        user.setFullName(request.getParameter("fullName"));
        user.setPhone(request.getParameter("phone"));
        user.setAddress(request.getParameter("address"));
        user.setCity(request.getParameter("city"));
        user.setPincode(request.getParameter("pincode"));

        boolean updated = userDAO.updateUser(user);

        if (updated) {
            // Refresh from Database
            User updatedUser = userDAO.getUserById(user.getUserId());
            session.setAttribute("loggedUser", updatedUser);
            request.setAttribute("user", updatedUser);
            request.setAttribute("success", "Profile updated successfully!");
        } else {
            request.setAttribute("user", user);
            request.setAttribute("error", "Update failed.");
        }
        request.getRequestDispatcher("/jsp/profile.jsp").forward(request, response);
    }
}