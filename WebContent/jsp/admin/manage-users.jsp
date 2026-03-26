<%@ page contentType="text/html;charset=UTF-8" import="java.util.*,com.app.MODEL.User"%>
<!DOCTYPE html><html><head><title>Admin - Users</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
<link rel="stylesheet" href="<%=request.getContextPath()%>/css/style.css">
</head><body>
<%@ include file="/jsp/admin-navbar.jsp" %>
<div class="container mt-4">
  <h3>Manage Users</h3>
  <% List<User> users = (List<User>)request.getAttribute("users");
     if(users != null && !users.isEmpty()){ %>
  <div class="table-responsive mt-3">
    <table class="table align-middle">
      <thead class="table-light">
        <tr><th>ID</th><th>Username</th><th>Email</th><th>Status</th><th>Action</th></tr>
      </thead>
      <tbody>
        <% for(User u : users){ %>
        <tr>
          <td><%=u.getUserId()%></td>
          <td><%=u.getUsername()%></td>
          <td><%=u.getEmail()%></td>
          <td><span class="badge <%=u.isActive()?"bg-success":"bg-secondary"%>"><%=u.isActive()?"Active":"Inactive"%></span></td>
          <td>
            <a class="btn btn-sm btn-outline-danger"
               href="<%=request.getContextPath()%>/AdminServlet?action=toggleUser&userId=<%=u.getUserId()%>&active=<%=!u.isActive()%>">
               <%=u.isActive()?"Deactivate":"Activate"%></a>
          </td>
        </tr>
        <% } %>
      </tbody>
    </table>
  </div>
  <% } else { %>
  <p class="text-muted">No users found.</p>
  <% } %>
</div>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body></html>