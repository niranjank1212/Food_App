<%@ page contentType="text/html;charset=UTF-8" import="java.util.*,com.app.MODEL.*"%>
<!DOCTYPE html><html><head><title>LuXBite Admin - Dashboard</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
<link rel="stylesheet" href="<%=request.getContextPath()%>/css/style.css">
</head><body>
<%@ include file="/jsp/admin-navbar.jsp" %>
<div class="container mt-4">
  <h2 class="mb-4">Dashboard</h2>
  <div class="row g-4">
    <div class="col-md-4">
      <div class="card shadow-sm summary-card">
        <div class="card-body">
          <small>Total Orders</small>
          <h3><%=request.getAttribute("totalOrders")%></h3>
        </div>
      </div>
    </div>
    <div class="col-md-4">
      <div class="card shadow-sm summary-card">
        <div class="card-body">
          <small>Total Users</small>
          <h3><%=request.getAttribute("totalUsers")%></h3>
        </div>
      </div>
    </div>
    <div class="col-md-4">
      <div class="card shadow-sm summary-card">
        <div class="card-body">
          <small>Total Restaurants</small>
          <h3><%=request.getAttribute("totalRestaurants")%></h3>
        </div>
      </div>
    </div>
  </div>

  <div class="card shadow-sm mt-4">
    <div class="card-body">
      <h4>Recent Orders</h4>
      <% List<Order> recent = (List<Order>)request.getAttribute("recentOrders");
         if(recent != null && !recent.isEmpty()){ %>
      <div class="table-responsive mt-3">
        <table class="table">
          <thead><tr><th>ID</th><th>User</th><th>Status</th><th>Total</th><th>Date</th></tr></thead>
          <tbody>
            <% for(Order o : recent){ %>
            <tr>
              <td>#<%=o.getOrderId()%></td>
              <td><%=o.getUserId()%></td>
              <td><span class="badge bg-primary"><%=o.getOrderStatus()%></span></td>
              <td>&#8377; <%=o.getFinalAmount()%></td>
              <td><%=o.getOrderDate()%></td>
            </tr>
            <% } %>
          </tbody>
        </table>
      </div>
      <% } else { %>
      <p class="text-muted mt-3">No orders found.</p>
      <% } %>
    </div>
  </div>
</div>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body></html>