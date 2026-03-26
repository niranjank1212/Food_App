<%@ page contentType="text/html;charset=UTF-8" import="java.util.*,com.app.MODEL.Restaurant"%>
<!DOCTYPE html><html><head><title>LuXBite - Restaurants</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
<link rel="stylesheet" href="<%=request.getContextPath()%>/css/style.css">
</head><body>
<%@ include file="/jsp/navbar.jsp" %>
<div class="container mt-4">
  <div class="row mb-4 align-items-center">
    <div class="col-md-8"><h2>&#127860; Restaurants Near You</h2></div>
    <div class="col-md-4">
      <form method="get" action="<%=request.getContextPath()%>/RestaurantServlet" class="d-flex">
        <input type="text" name="search" class="form-control me-2" placeholder="Search restaurants...">
        <button class="btn btn-danger">Search</button>
      </form>
    </div>
  </div>
  <div class="row">
    <% List<Restaurant> rests = (List<Restaurant>)request.getAttribute("restaurants");
       if(rests != null && !rests.isEmpty()){
         for(Restaurant r : rests){ %>
    <div class="col-md-4 mb-4">
      <div class="card h-100 shadow-sm restaurant-card">
        <div class="card-header bg-danger text-white text-center py-3">
          <h5 class="mb-0">&#127860; <%=r.getName()%></h5>
        </div>
        <div class="card-body">
          <p class="text-muted mb-1"><small><%=r.getCuisineType()%></small></p>
          <p class="mb-1"><strong>&#11088; <%=r.getRating()%></strong> • &#8987; <%=r.getDeliveryTime()%></p>
          <p class="mb-1"><small>&#128205; <%=r.getAddress()%></small></p>
        </div>
        <div class="card-footer bg-transparent">
          <a href="<%=request.getContextPath()%>/MenuServlet?restaurantId=<%=r.getRestaurantId()%>" class="btn btn-danger w-100">View Menu</a>
        </div>
      </div>
    </div>
    <%   }
       } else { %>
    <div class="col-12 text-center py-5">
      <h4 class="text-muted">No restaurants found. Try another search.</h4>
    </div>
    <% } %>
  </div>
</div>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body></html>