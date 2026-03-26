<%@ page contentType="text/html;charset=UTF-8" import="java.util.*,com.app.MODEL.*"%>
<!DOCTYPE html><html><head><title>LuXBite - Order Tracking</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
<link rel="stylesheet" href="<%=request.getContextPath()%>/css/style.css">
</head><body>
<%@ include file="/jsp/navbar.jsp" %>
<% Order order = (Order)request.getAttribute("order");
   DeliveryTracking tracking = (DeliveryTracking)request.getAttribute("tracking");
   List<DeliveryTracking> history = (List<DeliveryTracking>)request.getAttribute("trackingHistory");
%>
<div class="container mt-4">
  <div class="card shadow-sm">
    <div class="card-body">
      <h3 class="mb-3">Tracking Order #<%=order.getOrderId()%></h3>
      <p>Status: <span class="badge bg-primary"><%=order.getOrderStatus()%></span></p>
      <% if(tracking != null){ %>
      <p class="mb-1"><strong>Latest Update:</strong> <%=tracking.getStatus()%></p>
      <p class="text-muted mb-0"><%=tracking.getLocation()%></p>
      <% } %>
    </div>
  </div>
  <div class="card shadow-sm mt-3">
    <div class="card-body">
      <h5>Tracking History</h5>
      <ul class="timeline mt-4">
        <% if(history != null){
             for(DeliveryTracking t : history){ %>
        <li>
          <span class="timeline-title"><%=t.getStatus()%></span>
          <small class="text-muted d-block"><%=t.getUpdatedAt()%></small>
          <p class="mb-0"><%=t.getLocation()!=null?t.getLocation():""%></p>
        </li>
        <%   }
           } else { %>
        <li><span class="timeline-title">No updates yet</span></li>
        <% } %>
      </ul>
    </div>
  </div>
</div>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body></html>