package com.app.UTILITY;
import javax.servlet.http.*; import com.app.MODEL.*;
public class SessionUtil {
    public static final String USER_SESSION="loggedInUser";
    public static final String ADMIN_SESSION="loggedInAdmin";
    public static void setUserSession(HttpServletRequest req,User u){
        HttpSession s=req.getSession();
        s.setAttribute(USER_SESSION,u);
        s.setAttribute("userId",u.getUserId());
        s.setAttribute("username",u.getUsername());
        s.setAttribute("userType","CUSTOMER");
        s.setMaxInactiveInterval(1800);
    }
    public static void setAdminSession(HttpServletRequest req,Admin a){
        HttpSession s=req.getSession();
        s.setAttribute(ADMIN_SESSION,a);
        s.setAttribute("adminId",a.getAdminId());
        s.setAttribute("username",a.getUsername());
        s.setAttribute("userType","ADMIN");
        s.setMaxInactiveInterval(3600);
    }
    public static User getLoggedInUser(HttpServletRequest req){
        HttpSession s=req.getSession(false);
        return s!=null?(User)s.getAttribute(USER_SESSION):null;
    }
    public static Admin getLoggedInAdmin(HttpServletRequest req){
        HttpSession s=req.getSession(false);
        return s!=null?(Admin)s.getAttribute(ADMIN_SESSION):null;
    }
    public static boolean isUserLoggedIn(HttpServletRequest req){return getLoggedInUser(req)!=null;}
    public static boolean isAdminLoggedIn(HttpServletRequest req){return getLoggedInAdmin(req)!=null;}
    public static int getUserId(HttpServletRequest req){
        HttpSession s=req.getSession(false);
        return (s!=null&&s.getAttribute("userId")!=null)?(int)s.getAttribute("userId"):0;
    }
    public static int getCartId(HttpServletRequest req){
        HttpSession s=req.getSession(false);
        return (s!=null&&s.getAttribute("cartId")!=null)?(int)s.getAttribute("cartId"):0;
    }
    public static void setCartId(HttpServletRequest req,int id){req.getSession().setAttribute("cartId",id);}
    public static void logout(HttpServletRequest req){HttpSession s=req.getSession(false);if(s!=null)s.invalidate();}
}
