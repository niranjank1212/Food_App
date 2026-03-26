package com.app.MAIN;
import com.app.DAOIMPL.*; import com.app.MODEL.*; import com.app.UTILITY.SessionUtil;
import javax.servlet.*; import javax.servlet.http.*; import java.io.*;
public class CartServlet extends HttpServlet {
    protected void doGet(HttpServletRequest req,HttpServletResponse res) throws ServletException,IOException {
        if(!SessionUtil.isUserLoggedIn(req)){res.sendRedirect(req.getContextPath()+"/LoginServlet");return;}
        int cartId=SessionUtil.getCartId(req);
        CartDAOImpl dao=new CartDAOImpl();
        req.setAttribute("cartItems",dao.getCartItems(cartId));
        req.setAttribute("cartTotal",dao.getCartTotal(cartId));
        req.getRequestDispatcher("/jsp/cart.jsp").forward(req,res);
    }
    protected void doPost(HttpServletRequest req,HttpServletResponse res) throws ServletException,IOException {
        if(!SessionUtil.isUserLoggedIn(req)){res.sendRedirect(req.getContextPath()+"/LoginServlet");return;}
        String action=req.getParameter("action"); int cartId=SessionUtil.getCartId(req);
        CartDAOImpl dao=new CartDAOImpl();
        if("add".equals(action)){
            int itemId=Integer.parseInt(req.getParameter("itemId"));
            int qty=Integer.parseInt(req.getParameter("quantity"));
            MenuItem mi=new MenuItemDAOImpl().getMenuItemById(itemId);
            if(mi!=null) dao.addItemToCart(cartId,itemId,qty,mi.getDiscountedPrice());
            res.sendRedirect(req.getContextPath()+"/CartServlet");
        } else if("remove".equals(action)){
            dao.removeItemFromCart(Integer.parseInt(req.getParameter("cartItemId")));
            res.sendRedirect(req.getContextPath()+"/CartServlet");
        } else if("update".equals(action)){
            dao.updateCartItemQuantity(Integer.parseInt(req.getParameter("cartItemId")),Integer.parseInt(req.getParameter("quantity")));
            res.sendRedirect(req.getContextPath()+"/CartServlet");
        } else if("clear".equals(action)){
            dao.clearCart(cartId); res.sendRedirect(req.getContextPath()+"/CartServlet");
        }
    }
}
