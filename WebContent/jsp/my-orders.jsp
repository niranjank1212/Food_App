<%@ page contentType="text/html;charset=UTF-8" import="java.util.*,com.app.MODEL.*"%>
<!DOCTYPE html><html><head><title>LuXBite - My Orders</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
<link rel="stylesheet" href="<%=request.getContextPath()%>/css/style.css">
</head><body>
<%@ include file="/jsp/navbar.jsp" %>
<div class="container mt-4">
  <h2 class="mb-4">&#128218; Order History</h2>
  <% List<Order> orders = (List<Order>)request.getAttribute("orders");
     if(orders != null && !orders.isEmpty()){ %>
  <div class="table-responsive">
    <table class="table table-hover align-middle">
      <thead class="table-light">
        <tr>
          <th>ID</th><th>Status</th><th>Total</th><th>Payment</th><th>Date</th><th></th>
        </tr>
      </thead>
      <tbody>
        <% for(Order o : orders){ %>
        <tr>
          <td>#<%=o.getOrderId()%></td>
          <td><span class="badge bg-secondary"><%=o.getOrderStatus()%></span></td>
          <td>&#8377; <%=o.getFinalAmount()%></td>
          <td><%=o.getPaymentStatus()%></td>
          <td><%=o.getOrderDate()%></td>
          <td>
            <a href="<%=request.getContextPath()%>/OrderServlet?action=track&orderId=<%=o.getOrderId()%>" class="btn btn-sm btn-outline-danger">Track</a>
          </td>
        </tr>
        <% } %>
      </tbody>
    </table>
  </div>
  <% } else { %>
  <div class="text-center py-5">
    <h4 class="text-muted">No orders yet</h4>
    <a href="<%=request.getContextPath()%>/RestaurantServlet" class="btn btn-danger mt-3">Start Ordering</a>
  </div>
  <% } %>
</div>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body></html>