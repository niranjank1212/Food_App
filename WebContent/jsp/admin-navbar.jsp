<%@ page import="com.app.UTILITY.SessionUtil"%>
<%
if(!SessionUtil.isAdminLoggedIn(request)){
  response.sendRedirect(request.getContextPath()+"/LoginServlet");
  return;
}
%>
<nav class="navbar navbar-expand-lg navbar-dark bg-dark shadow-sm">
  <div class="container">
    <a class="navbar-brand fw-bold" href="<%=request.getContextPath()%>/AdminServlet">&#128187; LuXBite Admin</a>
    <button class="navbar-toggler" type="button" data-bs-toggle="collapse" data-bs-target="#adminNav">
      <span class="navbar-toggler-icon"></span>
    </button>
    <div class="collapse navbar-collapse" id="adminNav">
      <ul class="navbar-nav ms-auto">
        <li class="nav-item"><a class="nav-link" href="<%=request.getContextPath()%>/AdminServlet">Dashboard</a></li>
        <li class="nav-item"><a class="nav-link" href="<%=request.getContextPath()%>/AdminServlet?action=restaurants">Restaurants</a></li>
        <li class="nav-item"><a class="nav-link" href="<%=request.getContextPath()%>/AdminServlet?action=menu">Menu Items</a></li>
        <li class="nav-item"><a class="nav-link" href="<%=request.getContextPath()%>/AdminServlet?action=orders">Orders</a></li>
        <li class="nav-item"><a class="nav-link" href="<%=request.getContextPath()%>/AdminServlet?action=users">Users</a></li>
        <li class="nav-item ms-lg-3">
          <a class="btn btn-danger" href="<%=request.getContextPath()%>/LogoutServlet">Logout</a>
        </li>
      </ul>
    </div>
  </div>
</nav>