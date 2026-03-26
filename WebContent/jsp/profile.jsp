<%@ page contentType="text/html;charset=UTF-8" import="com.app.MODEL.User"%>
<!DOCTYPE html>
<html>
<head>
  <title>LuXBite - Profile</title>
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
  <link rel="stylesheet" href="<%=request.getContextPath()%>/css/style.css">
</head>
<body>
<%@ include file="/jsp/navbar.jsp" %>

<%
    User user = (User) request.getAttribute("user");
    if (user == null) {
%>
<div class="container mt-5">
  <div class="alert alert-warning text-center">
    Your session expired. Please <a href="<%=request.getContextPath()%>/login.jsp" class="alert-link">log in again</a>.
  </div>
</div>
</body>
</html>
<%
        return;
    }
%>

<div class="container mt-4">
  <div class="row justify-content-center">
    <div class="col-md-6">
      <div class="card shadow-sm">
        <div class="card-body">
          <h3 class="mb-4">&#128100; Profile</h3>

          <% if (request.getAttribute("message") != null) { %>
            <div class="alert alert-success"><%=request.getAttribute("message")%></div>
          <% } else if (request.getAttribute("error") != null) { %>
            <div class="alert alert-danger"><%=request.getAttribute("error")%></div>
          <% } %>

          <form method="post" action="<%=request.getContextPath()%>/ProfileServlet">
            <div class="mb-3">
              <label class="form-label">Full Name</label>
              <input type="text" name="fullName" class="form-control" value="<%=user.getFullName()%>">
            </div>
            <div class="mb-3">
              <label class="form-label">Phone</label>
              <input type="text" name="phone" class="form-control" value="<%=user.getPhone()%>">
            </div>
            <div class="mb-3">
              <label class="form-label">Address</label>
              <textarea name="address" class="form-control" rows="2"><%=user.getAddress()%></textarea>
            </div>
            <div class="mb-3">
              <label class="form-label">City</label>
              <input type="text" name="city" class="form-control" value="<%=user.getCity()%>">
            </div>
            <div class="mb-3">
              <label class="form-label">Pincode</label>
              <input type="text" name="pincode" class="form-control" value="<%=user.getPincode()%>">
            </div>
            <button class="btn btn-danger w-100" type="submit">Update Profile</button>
          </form>
        </div>
      </div>
    </div>
  </div>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
