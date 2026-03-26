<%@ page contentType="text/html;charset=UTF-8" import="java.util.*,com.app.MODEL.Restaurant"%>
<!DOCTYPE html><html><head><title>Admin - Restaurants</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
<link rel="stylesheet" href="<%=request.getContextPath()%>/css/style.css">
</head><body>
<%@ include file="/jsp/admin-navbar.jsp" %>
<div class="container mt-4">
  <h3>Manage Restaurants</h3>
  <% List<Restaurant> restaurants = (List<Restaurant>)request.getAttribute("restaurants");
     if(restaurants != null && !restaurants.isEmpty()){ %>
  <div class="table-responsive mt-3">
    <table class="table align-middle">
      <thead class="table-light">
        <tr><th>ID</th><th>Name</th><th>Cuisine</th><th>Active</th><th>Action</th></tr>
      </thead>
      <tbody>
        <% for(Restaurant r : restaurants){ %>
        <tr>
          <td><%=r.getRestaurantId()%></td>
          <td><%=r.getName()%></td>
          <td><%=r.getCuisineType()%></td>
          <td><span class="badge <%=r.isActive()?"bg-success":"bg-secondary"%>"><%=r.isActive()?"Active":"Inactive"%></span></td>
          <td>
            <a class="btn btn-sm btn-outline-danger"
               href="<%=request.getContextPath()%>/AdminServlet?action=toggleRestaurant&restaurantId=<%=r.getRestaurantId()%>&active=<%=!r.isActive()%>">
               <%=r.isActive()?"Disable":"Enable"%></a>
          </td>
        </tr>
        <% } %>
      </tbody>
    </table>
  </div>
  <% } else { %>
  <p class="text-muted">No restaurants found.</p>
  <% } %>
</div>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body></html>