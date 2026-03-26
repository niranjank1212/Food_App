<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
  <title>Complete UPI Payment</title>
  <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css">
</head>
<body class="bg-light">
  <div class="container mt-5">
    <div class="card shadow-sm">
      <div class="card-body text-center">
        <h3 class="mb-3">Pay ₹${amount} via UPI</h3>

        <p class="text-muted">
          Tap the button below to open your UPI app. If it doesn't open automatically,
          copy the link and paste it in your preferred UPI app.
        </p>

        <a class="btn btn-primary btn-lg" href="${upiUrl}">
          Pay with UPI (Google Pay / PhonePe / Paytm)
        </a>

        <div class="mt-4">
          <label class="form-label">UPI deep link</label>
          <textarea class="form-control" rows="3" readonly>${upiUrl}</textarea>
        </div>

        <div class="mt-4">
          <a class="btn btn-success" href="${pageContext.request.contextPath}/PaymentSuccessServlet?orderId=${orderId}">
            I’ve completed the payment
          </a>
          <a class="btn btn-outline-secondary ms-2" href="${pageContext.request.contextPath}/payment.jsp">
            Choose another method
          </a>
        </div>
      </div>
    </div>
  </div>
</body>
</html>