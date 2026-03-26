<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>UPI Payment Simulation</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <style>
        #processing { display: none; }
        .qr-code { width: 200px; height: 200px; background: #eee; border: 1px solid #ccc; display: flex; align-items: center; justify-content: center; margin: 0 auto; }
    </style>
</head>
<body class="bg-light">
<div class="container mt-5">
    <div class="row justify-content-center">
        <div class="col-md-5 text-center">
            <div class="card shadow" id="payment-form">
                <div class="card-body">
                    <h3>UPI Payment</h3>
                    <p class="text-muted">Amount to Pay: <strong>₹ ${amount}</strong></p>
                    
                    <div class="qr-code mb-3">
                        <img src="https://api.qrserver.com/v1/create-qr-code/?size=150x150&data=LuxBitePayment" alt="QR Code">
                    </div>
                    
                    <div class="mb-3 text-start">
                        <label class="form-label">Enter your UPI ID</label>
                        <input type="text" id="upiId" class="form-control" placeholder="example@oksbi">
                    </div>
                    
                    <button type="button" onclick="startProcess()" class="btn btn-primary w-100">Verify & Pay</button>
                </div>
            </div>

            <!-- This part is hidden until user clicks pay -->
            <div class="card shadow p-5" id="processing">
                <div class="spinner-border text-danger mb-3" role="status"></div>
                <h4>Processing Payment...</h4>
                <p>Please do not refresh or close the window.</p>
            </div>
        </div>
    </div>
</div>

<script>
    function startProcess() {
        var upi = document.getElementById("upiId").value;
        if(upi === "") { alert("Please enter a valid UPI ID"); return; }

        // Hide form, show processing
        document.getElementById("payment-form").style.display = "none";
        document.getElementById("processing").style.display = "block";

        // Wait 3 seconds then redirect
        setTimeout(function() {
            window.location.href = "<%=request.getContextPath()%>/jsp/orderSuccess.jsp?id=${orderId}&mode=UPI";
        }, 3000);
    }
</script>
</body>
</html>