<%@ page contentType="text/html;charset=UTF-8" import="com.app.MODEL.Order"%>
<!DOCTYPE html><html><head><title>LuXBite - Payment</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
<link rel="stylesheet" href="<%=request.getContextPath()%>/css/style.css">
</head><body>
<%@ include file="/jsp/navbar.jsp" %>
<% Order order = (Order)request.getAttribute("order"); %>
<div class="container mt-4">
  <div class="row justify-content-center">
    <div class="col-md-6">
      <div class="card shadow">
        <div class="card-body">
          <h3 class="mb-3 text-center">&#128179; Complete Payment</h3>
          <p class="text-muted text-center">Order ID: <strong>#<%=order.getOrderId()%></strong></p>
          <h4 class="text-center mb-4">&#8377; <%=order.getFinalAmount()%></h4>
          <form method="post" action="<%=request.getContextPath()%>/PaymentServlet">
            <input type="hidden" name="orderId" value="<%=order.getOrderId()%>">
            <div class="mb-3">
              <label class="form-label">Select Payment Method</label>
              <select name="paymentMethod" class="form-select" required>
                <option value="UPI">UPI</option>
                <option value="CARD">Credit/Debit Card</option>
                <option value="WALLET">Wallet</option>
              </select>
            </div>
            <button class="btn btn-danger w-100 py-2">Pay Now</button>
          </form>
        </div>
      </div>
    </div>
  </div>
</div>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body></html>