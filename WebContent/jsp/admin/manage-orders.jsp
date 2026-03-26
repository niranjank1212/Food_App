<%@ page contentType="text/html;charset=UTF-8" import="java.util.*,com.app.MODEL.Order"%>
<!DOCTYPE html><html><head><title>Admin - Orders</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
<link rel="stylesheet" href="<%=request.getContextPath()%>/css/style.css">
</head><body>
<%@ include file="/jsp/admin-navbar.jsp" %>
<div class="container mt-4">
  <h3>Manage Orders</h3>
  <% List<Order> orders = (List<Order>)request.getAttribute("orders");
     if(orders != null && !orders.isEmpty()){ %>
  <div class="table-responsive mt-3">
    <table class="table align-middle">
      <thead class="table-light">
        <tr><th>ID</th><th>User</th><th>Status</th><th>Payment</th><th>Total</th><th>Update</th></tr>
      </thead>
      <tbody>
        <% for(Order o : orders){ %>
        <tr>
          <td>#<%=o.getOrderId()%></td>
          <td><%=o.getUserId()%></td>
          <td><span class="badge bg-secondary"><%=o.getOrderStatus()%></span></td>
          <td><%=o.getPaymentStatus()%></td>
          <td>&#8377; <%=o.getFinalAmount()%></td>
          <td>
            <form method="get" action="<%=request.getContextPath()%>/AdminServlet" class="d-flex">
              <input type="hidden" name="action" value="updateOrderStatus">
              <input type="hidden" name="orderId" value="<%=o.getOrderId()%>">
              <select name="status" class="form-select form-select-sm me-2">
                <option value="CONFIRMED">CONFIRMED</option>
                <option value="PREPARING">PREPARING</option>
                <option value="OUT_FOR_DELIVERY">OUT_FOR_DELIVERY</option>
                <option value="DELIVERED">DELIVERED</option>
                <option value="CANCELLED">CANCELLED</option>
              </select>
              <button class="btn btn-sm btn-danger">Update</button>
            </form>
          </td>
        </tr>
        <% } %>
      </tbody>
    </table>
  </div>
  <% } else { %>
  <p class="text-muted">No orders yet.</p>
  <% } %>
</div>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body></html>