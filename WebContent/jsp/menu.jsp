<%@ page contentType="text/html;charset=UTF-8" import="java.util.*,com.app.MODEL.*"%>
<!DOCTYPE html><html><head><title>LuXBite - Menu</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
<link rel="stylesheet" href="<%=request.getContextPath()%>/css/style.css">
</head><body>
<%@ include file="/jsp/navbar.jsp" %>
<div class="container mt-4">
  <div class="d-flex justify-content-between align-items-center mb-4">
    <div>
      <% Restaurant restaurant = (Restaurant)request.getAttribute("restaurant"); %>
      <h2 class="mb-1">&#129385; <%=restaurant.getName()%></h2>
      <p class="text-muted mb-0"><%=restaurant.getCuisineType()%> • &#11088; <%=restaurant.getRating()%></p>
      <small class="text-muted">&#8987; <%=restaurant.getDeliveryTime()%></small>
    </div>
    <a href="<%=request.getContextPath()%>/CartServlet" class="btn btn-danger">&#128722; View Cart</a>
  </div>

  <div class="row">
    <% List<MenuItem> menuItems = (List<MenuItem>)request.getAttribute("menuItems");
       if(menuItems != null && !menuItems.isEmpty()){
         for(MenuItem item : menuItems){ %>
    <div class="col-md-6 mb-4">
      <div class="card h-100 shadow-sm">
        <div class="card-body d-flex flex-column">
          <div class="d-flex justify-content-between">
            <div>
              <h5 class="mb-1"><%=item.getItemName()%></h5>
              <p class="text-muted small mb-2"><%=item.getDescription()%></p>
              <p class="fw-bold mb-2">&#8377; <%=item.getDiscountedPrice()%>
                <% if(item.getDiscountPercentage() > 0){ %>
                  <span class="badge bg-success ms-2">-<%=item.getDiscountPercentage()%>%</span>
                <% } %>
              </p>
              <small class="text-muted">&#11088; <%=item.getRating()%></small>
            </div>
          </div>
          <form method="post" action="<%=request.getContextPath()%>/CartServlet" class="mt-auto">
            <input type="hidden" name="action" value="add">
            <input type="hidden" name="itemId" value="<%=item.getItemId()%>">
            <div class="d-flex align-items-center">
              <input type="number" name="quantity" value="1" min="1" class="form-control w-25 me-3">
              <button class="btn btn-danger flex-grow-1">Add to Cart</button>
            </div>
          </form>
        </div>
      </div>
    </div>
    <%   }
       } else { %>
    <div class="col-12 text-center py-5">
      <h4 class="text-muted">No menu items available</h4>
    </div>
    <% } %>
  </div>
</div>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body></html>