<%@ page contentType="text/html;charset=UTF-8" import="java.util.*,com.app.MODEL.*"%>
<!DOCTYPE html><html><head><title>Admin - Menu Management</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
<link rel="stylesheet" href="<%=request.getContextPath()%>/css/style.css">
</head><body>
<%@ include file="/jsp/admin-navbar.jsp" %>
<div class="container mt-4">
  <h3>Menu Management</h3>
  <form method="get" class="row g-3 align-items-end" action="<%=request.getContextPath()%>/AdminServlet">
    <input type="hidden" name="action" value="menu">
    <div class="col-md-6">
      <label class="form-label">Select Restaurant</label>
      <select class="form-select" name="restaurantId" required>
        <option value="">Choose...</option>
        <% List<Restaurant> restaurants = (List<Restaurant>)request.getAttribute("restaurants");
           Integer selectedId = (Integer)request.getAttribute("selectedRestaurantId");
           if(restaurants != null){
             for(Restaurant r : restaurants){ %>
        <option value="<%=r.getRestaurantId()%>" <%=selectedId!=null && selectedId==r.getRestaurantId()?"selected":""%>>
          <%=r.getName()%>
        </option>
        <%   }
           } %>
      </select>
    </div>
    <div class="col-md-3">
      <label class="form-label">Category</label>
      <select class="form-select" name="categoryId">
        <option value="">All</option>
        <% List<Category> categories = (List<Category>)request.getAttribute("categories");
           if(categories != null){
             for(Category c : categories){ %>
        <option value="<%=c.getCategoryId()%>"><%=c.getCategoryName()%></option>
        <%   }
           } %>
      </select>
    </div>
    <div class="col-md-3">
      <button class="btn btn-danger w-100">Load Menu</button>
    </div>
  </form>

  <% List<MenuItem> menuItems = (List<MenuItem>)request.getAttribute("menuItems");
     if(menuItems != null && !menuItems.isEmpty()){ %>
  <div class="table-responsive mt-4">
    <table class="table align-middle">
      <thead class="table-light">
        <tr><th>ID</th><th>Item</th><th>Price</th><th>Available</th></tr>
      </thead>
      <tbody>
        <% for(MenuItem m : menuItems){ %>
        <tr>
          <td><%=m.getItemId()%></td>
          <td><%=m.getItemName()%></td>
          <td>&#8377; <%=m.getPrice()%></td>
          <td><span class="badge <%=m.isAvailable()?"bg-success":"bg-secondary"%>"><%=m.isAvailable()?"Yes":"No"%></span></td>
        </tr>
        <% } %>
      </tbody>
    </table>
  </div>
  <% } else if(request.getParameter("restaurantId") != null) { %>
  <p class="text-muted mt-4">No menu items for this restaurant.</p>
  <% } %>
</div>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body></html>