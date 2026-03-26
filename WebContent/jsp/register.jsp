<%@ page contentType="text/html;charset=UTF-8"%>
<!DOCTYPE html><html><head><title>LuXBite - Register</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
<link rel="stylesheet" href="<%=request.getContextPath()%>/css/style.css">
</head><body class="bg-light">
<div class="container mt-4"><div class="row justify-content-center"><div class="col-md-6">
<div class="card shadow border-0 rounded-4">
<div class="card-header bg-danger text-white text-center py-3">
<h3 class="mb-0">&#127859; Create Account</h3></div>
<div class="card-body p-4">
<% String err=(String)request.getAttribute("error"); if(err!=null){%>
<div class="alert alert-danger"><%=err%></div><%}%>
<form method="post" action="<%=request.getContextPath()%>/RegisterServlet">
<div class="row">
<div class="col-md-6 mb-3"><label class="form-label">Full Name *</label>
<input type="text" name="fullName" class="form-control" required></div>
<div class="col-md-6 mb-3"><label class="form-label">Username *</label>
<input type="text" name="username" class="form-control" required></div>
</div>
<div class="mb-3"><label class="form-label">Email *</label>
<input type="email" name="email" class="form-control" required></div>
<div class="mb-3"><label class="form-label">Password *</label>
<input type="password" name="password" class="form-control" required minlength="6"></div>
<div class="mb-3"><label class="form-label">Phone</label>
<input type="text" name="phone" class="form-control" maxlength="10"></div>
<div class="mb-3"><label class="form-label">Address</label>
<textarea name="address" class="form-control" rows="2"></textarea></div>
<div class="row">
<div class="col-md-6 mb-3"><label class="form-label">City</label>
<input type="text" name="city" class="form-control"></div>
<div class="col-md-6 mb-3"><label class="form-label">Pincode</label>
<input type="text" name="pincode" class="form-control" maxlength="6"></div>
</div>
<button type="submit" class="btn btn-danger w-100">Register</button>
</form>
<hr><p class="text-center mb-0">Already have account? <a href="<%=request.getContextPath()%>/LoginServlet">Login</a></p>
</div></div></div></div></div>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body></html>
