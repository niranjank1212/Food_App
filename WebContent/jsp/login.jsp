<%@ page contentType="text/html;charset=UTF-8"%>
<!DOCTYPE html><html><head><title>LuXBite - Login</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
<link rel="stylesheet" href="<%=request.getContextPath()%>/css/style.css">
</head><body class="bg-light">
<div class="container mt-5"><div class="row justify-content-center"><div class="col-md-5">
<div class="card shadow-lg border-0 rounded-4">
<div class="card-header bg-danger text-white text-center py-4 rounded-top-4">
<h2 class="mb-0">&#127859; LuXBite</h2><p class="mb-0">Premium Food Delivery</p></div>
<div class="card-body p-4">
<% String err=(String)request.getAttribute("error"); if(err!=null){%>
<div class="alert alert-danger"><%=err%></div><%}%>
<% String suc=request.getParameter("success"); if("registered".equals(suc)){%>
<div class="alert alert-success">Registration successful! Please login.</div><%}%>
<form method="post" action="<%=request.getContextPath()%>/LoginServlet">
<div class="mb-3"><label class="form-label">Role</label>
<select name="role" class="form-select"><option value="user">Customer</option><option value="admin">Admin</option></select></div>
<div class="mb-3"><label class="form-label">Username / Email</label>
<input type="text" name="username" class="form-control" required placeholder="Enter username or email"></div>
<div class="mb-3"><label class="form-label">Password</label>
<input type="password" name="password" class="form-control" required placeholder="Enter password"></div>
<button type="submit" class="btn btn-danger w-100 py-2">Login</button>
</form>
<hr><p class="text-center mb-0">New user? <a href="<%=request.getContextPath()%>/RegisterServlet">Register here</a></p>
</div></div></div></div></div>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body></html>
