<%@ page contentType="text/html;charset=UTF-8" import="com.app.MODEL.Order"%>
<!DOCTYPE html><html><head><title>LuXBite - Order Confirmation</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
<link rel="stylesheet" href="<%=request.getContextPath()%>/css/style.css">
</head><body>
<%@ include file="/jsp/navbar.jsp" %>
<% Order order = (Order)request.getAttribute("order"); %>
<div class="container mt-5">
  <div class="row justify-content-center">
    <div class="col-md-6 text-center">
      <div class="card shadow-lg border-0">
        <div class="card-body py-5">
          <div class="mb-4">
            <span class="display-1 text-success">&#10003;</span>
          </div>
          <h3>Order Confirmed!</h3>
          <p class="text-muted mb-4">Your delicious meal is on the way.</p>
          <p class="mb-2">Order ID: <strong>#<%=order.getOrderId()%></strong></p>
          <p class="mb-4">Amount Paid: <strong>&#8377; <%=order.getFinalAmount()%></strong></p>
          <a href="<%=request.getContextPath()%>/OrderServlet?action=track&orderId=<%=order.getOrderId()%>" class="btn btn-danger w-100 mb-3">Track Order</a>
          <a href="<%=request.getContextPath()%>/RestaurantServlet" class="btn btn-outline-secondary w-100">Order Again</a>
        </div>
      </div>
    </div>
  </div>
</div>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body></html>