<%@ page contentType="text/html;charset=UTF-8" import="java.util.*,com.app.MODEL.*"%>
<!DOCTYPE html><html><head><title>LuXBite - Cart</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
<link rel="stylesheet" href="<%=request.getContextPath()%>/css/style.css">
</head><body>
<%@ include file="/jsp/navbar.jsp" %>
<div class="container mt-4">
  <h2 class="mb-4">&#128722; My Cart</h2>
  <% List<CartItem> cartItems = (List<CartItem>)request.getAttribute("cartItems");
     double cartTotal = (double)request.getAttribute("cartTotal");
     if(cartItems != null && !cartItems.isEmpty()){ %>
  <div class="table-responsive">
    <table class="table align-middle">
      <thead class="table-light">
        <tr>
          <th>Item</th><th>Quantity</th><th>Price</th><th>Subtotal</th><th></th>
        </tr>
      </thead>
      <tbody>
        <% for(CartItem ci : cartItems){ %>
        <tr>
          <td><strong><%=ci.getMenuItem()!=null?ci.getMenuItem().getItemName():"Item"%></strong></td>
          <td>
            <form method="post" action="<%=request.getContextPath()%>/CartServlet" class="d-flex">
              <input type="hidden" name="action" value="update">
              <input type="hidden" name="cartItemId" value="<%=ci.getCartItemId()%>">
              <input type="number" name="quantity" min="1" value="<%=ci.getQuantity()%>" class="form-control w-50 me-2">
              <button class="btn btn-outline-secondary btn-sm">Update</button>
            </form>
          </td>
          <td>&#8377; <%=ci.getPrice()%></td>
          <td class="fw-semibold">&#8377; <%=ci.getSubtotal()%></td>
          <td>
            <form method="post" action="<%=request.getContextPath()%>/CartServlet">
              <input type="hidden" name="action" value="remove">
              <input type="hidden" name="cartItemId" value="<%=ci.getCartItemId()%>">
              <button class="btn btn-outline-danger btn-sm">&times;</button>
            </form>
          </td>
        </tr>
        <% } %>
      </tbody>
    </table>
  </div>
  <div class="d-flex justify-content-between align-items-center">
    <h4>Total: &#8377; <%=cartTotal%></h4>
    <div>
      <a href="<%=request.getContextPath()%>/RestaurantServlet" class="btn btn-outline-secondary">Continue Ordering</a>
      <a href="<%=request.getContextPath()%>/OrderServlet" class="btn btn-danger ms-2">Checkout</a>
    </div>
  </div>
  <% } else { %>
  <div class="text-center py-5">
    <h4 class="text-muted">Your cart is empty</h4>
    <a href="<%=request.getContextPath()%>/RestaurantServlet" class="btn btn-danger mt-3">Browse Restaurants</a>
  </div>
  <% } %>
</div>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body></html>