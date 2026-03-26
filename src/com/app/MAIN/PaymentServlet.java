//package com.app.MAIN;
//import com.app.DAOIMPL.*; import com.app.MODEL.*; import com.app.UTILITY.SessionUtil;
//import javax.servlet.*; import javax.servlet.http.*; import java.io.*;
//public class PaymentServlet extends HttpServlet {
//    protected void doGet(HttpServletRequest req,HttpServletResponse res) throws ServletException,IOException {
//        if(!SessionUtil.isUserLoggedIn(req)){res.sendRedirect(req.getContextPath()+"/LoginServlet");return;}
//        int orderId=Integer.parseInt(req.getParameter("orderId"));
//        req.setAttribute("order",new OrderDAOImpl().getOrderById(orderId));
//        req.getRequestDispatcher("/jsp/payment.jsp").forward(req,res);
//    }
//    protected void doPost(HttpServletRequest req,HttpServletResponse res) throws ServletException,IOException {
//        int orderId=Integer.parseInt(req.getParameter("orderId"));
//        String method=req.getParameter("paymentMethod");
//        Order o=new OrderDAOImpl().getOrderById(orderId);
//        Payment p=new Payment(); p.setOrderId(orderId); p.setPaymentMethod(method); p.setAmount(o.getFinalAmount());
//        PaymentDAOImpl pd=new PaymentDAOImpl(); int pid=pd.createPayment(p);
//        String txnId="TXN"+System.currentTimeMillis();
//        pd.updatePaymentTransaction(pid,txnId,"COMPLETED");
//        new OrderDAOImpl().updatePaymentStatus(orderId,"COMPLETED");
//        new OrderDAOImpl().updateOrderStatus(orderId,"CONFIRMED");
//        res.sendRedirect(req.getContextPath()+"/OrderServlet?action=confirm&orderId="+orderId);
//    }
//}



//package com.app.MAIN;
//
//import javax.servlet.*;
//import javax.servlet.http.*;
//import java.io.IOException;
//import java.net.URLEncoder;
//import java.nio.charset.StandardCharsets;
//
//public class PaymentServlet extends HttpServlet {
//
//    @Override
//    protected void doPost(HttpServletRequest request, HttpServletResponse response)
//            throws ServletException, IOException {
//
//        String paymentMethod = request.getParameter("paymentMethod");  // cod / card / upi
//        String orderId = request.getParameter("orderId");
//        String totalAmount = request.getParameter("totalAmount");
//
//        if (paymentMethod == null) {
//            request.setAttribute("error", "Please choose a payment method.");
//            request.getRequestDispatcher("/jsp/payment.jsp").forward(request, response);
//            return;
//        }
//
//        switch (paymentMethod.toLowerCase()) {
//            case "cod":
//                request.setAttribute("orderId", orderId);
//                request.setAttribute("amount", totalAmount);
//                request.getRequestDispatcher("/jsp/payment-cod.jsp").forward(request, response);
//                break;
//
//            case "card":
//                request.setAttribute("orderId", orderId);
//                request.setAttribute("amount", totalAmount);
//                request.getRequestDispatcher("/jsp/payment-card.jsp").forward(request, response);
//                break;
//
//            case "upi":
//                String upiId = request.getParameter("upiId");
//                if (upiId == null || upiId.isBlank()) {
//                    request.setAttribute("error", "Please enter your UPI ID.");
//                    request.getRequestDispatcher("/jsp/payment-upi.jsp").forward(request, response);
//                    return;
//                }
//                String payee = "LuxBite";
//                String remarks = "LuxBite Order " + orderId;
//
//                String upiUrl = String.format(
//                        "upi://pay?pa=%s&pn=%s&mc=&tid=%s&tr=%s&tn=%s&am=%s&cu=INR",
//                        urlEncode(upiId), urlEncode(payee), urlEncode(orderId),
//                        urlEncode(orderId), urlEncode(remarks), urlEncode(totalAmount)
//                );
//
//                request.setAttribute("upiUrl", upiUrl);
//                request.setAttribute("orderId", orderId);
//                request.setAttribute("amount", totalAmount);
//                request.getRequestDispatcher("/jsp/payment-upi-redirect.jsp").forward(request, response);
//                break;
//
//            default:
//                request.setAttribute("error", "Unknown payment method selected.");
//                request.getRequestDispatcher("/jsp/payment.jsp").forward(request, response);
//        }
//    }
//
//    private String urlEncode(String value) {
//        return URLEncoder.encode(value, StandardCharsets.UTF_8);
//    }
//}



package com.app.MAIN;
import javax.servlet.*;
import javax.servlet.http.*;
import java.io.IOException;

public class PaymentServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String method = request.getParameter("paymentMethod");
        String orderId = request.getParameter("orderId");
        String amount = request.getParameter("totalAmount");

        if ("COD".equals(method)) {
            // Redirect to success page for COD
            response.sendRedirect(request.getContextPath() + "/jsp/orderSuccess.jsp?id=" + orderId + "&mode=COD");

        } else if ("CARD".equals(method)) {
            // Forward to card details page
            request.setAttribute("amount", amount);
            request.setAttribute("orderId", orderId);
            request.getRequestDispatcher("/jsp/payment-card.jsp").forward(request, response);

        } else if ("UPI".equals(method)) {
            // Forward to your new UPI Simulation page
            request.setAttribute("amount", amount);
            request.setAttribute("orderId", orderId);
            request.getRequestDispatcher("/jsp/upiPayment.jsp").forward(request, response);
        }
    }
}