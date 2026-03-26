<%@ page contentType="text/html;charset=UTF-8" import="java.util.*,com.app.MODEL.*"%>
<!DOCTYPE html><html><head><title>LuXBite - Checkout</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
<link rel="stylesheet" href="<%=request.getContextPath()%>/css/style.css">
</head><body>
<%@ include file="/jsp/navbar.jsp" %>
<%
List<CartItem> cartItems = (List<CartItem>)request.getAttribute("cartItems");
double cartTotal = (double)request.getAttribute("cartTotal");
User user = (User)request.getAttribute("user");
%>
<div class="container mt-4">
  <div class="row g-4">
    <div class="col-lg-7">
      <div class="card shadow-sm">
        <div class="card-body">
          <h4 class="mb-3">&#128238; Delivery Details</h4>
          <form method="post" action="<%=request.getContextPath()%>/OrderServlet">
            <div class="mb-3">
              <label class="form-label">Delivery Address</label>
              <textarea name="deliveryAddress" class="form-control" rows="3" required><%=user!=null?user.getAddress():""%></textarea>
            </div>
            <% if(cartItems != null && !cartItems.isEmpty()){
                 CartItem first = cartItems.get(0);
                 int restaurantId = first.getMenuItem()!=null?first.getMenuItem().getRestaurantId():0; %>
            <input type="hidden" name="restaurantId" value="<%=restaurantId%>">
            <% } %>
            <div class="mb-3">
              <label class="form-label">Payment Method</label>
              <select name="paymentMethod" class="form-select" required>
                <option value="COD">Cash on Delivery</option>
                <option value="CARD">Credit/Debit Card</option>
                <option value="UPI">UPI</option>
              </select>
            </div>
            <button class="btn btn-danger w-100 py-2">Place Order</button>
          </form>
        </div>
      </div>
    </div>
    <div class="col-lg-5">
      <div class="card shadow-sm">
        <div class="card-body">
          <h4 class="mb-3">&#128179; Order Summary</h4>
          <% if(cartItems != null){
               for(CartItem ci : cartItems){ %>
          <div class="d-flex justify-content-between mb-2">
            <div>
              <strong><%=ci.getMenuItem()!=null?ci.getMenuItem().getItemName():"Item"%></strong>
              <small class="text-muted d-block">Qty: <%=ci.getQuantity()%></small>
            </div>
            <span>&#8377; <%=ci.getSubtotal()%></span>
          </div>
          <% } } %>
          <hr>
          <div class="d-flex justify-content-between">
            <span>Total</span><strong>&#8377; <%=cartTotal%></strong>
          </div>
        </div>
      </div>
    </div>
  </div>
</div>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body></html>