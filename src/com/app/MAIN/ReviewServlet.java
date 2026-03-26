package com.app.MAIN;
import com.app.DAOIMPL.*; import com.app.MODEL.*; import com.app.UTILITY.SessionUtil;
import javax.servlet.*; import javax.servlet.http.*; import java.io.*;
public class ReviewServlet extends HttpServlet {
    protected void doPost(HttpServletRequest req,HttpServletResponse res) throws ServletException,IOException {
        if(!SessionUtil.isUserLoggedIn(req)){res.sendRedirect(req.getContextPath()+"/LoginServlet");return;}
        int userId=SessionUtil.getUserId(req);
        int restaurantId=Integer.parseInt(req.getParameter("restaurantId"));
        int orderId=Integer.parseInt(req.getParameter("orderId"));
        int rating=Integer.parseInt(req.getParameter("rating"));
        String text=req.getParameter("reviewText");
        Review r=new Review(); r.setUserId(userId); r.setRestaurantId(restaurantId);
        r.setOrderId(orderId); r.setRating(rating); r.setReviewText(text);
        new ReviewDAOImpl().addReview(r);
        res.sendRedirect(req.getContextPath()+"/OrderServlet?action=history");
    }
}
