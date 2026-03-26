package com.app.MAIN;
import com.app.UTILITY.SessionUtil;
import javax.servlet.*; import javax.servlet.http.*; import java.io.*;
public class LogoutServlet extends HttpServlet {
    protected void doGet(HttpServletRequest req,HttpServletResponse res) throws ServletException,IOException {
        SessionUtil.logout(req); res.sendRedirect(req.getContextPath()+"/LoginServlet");
    }
}
