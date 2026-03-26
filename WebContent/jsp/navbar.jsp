<%@ page import="com.app.UTILITY.SessionUtil,com.app.MODEL.User" %>
<%
User navUser = SessionUtil.getLoggedInUser(request);
boolean navAdmin = SessionUtil.isAdminLoggedIn(request);
%>
<nav class="navbar navbar-expand-lg navbar-dark bg-danger shadow-sm">
  <div class="container">
    <a class="navbar-brand fw-bold" href="<%=request.getContextPath()%>/RestaurantServlet">&#127859; LuXBite</a>
    <button class="navbar-toggler" type="button" data-bs-toggle="collapse" data-bs-target="#navMain">
      <span class="navbar-toggler-icon"></span>
    </button>
    <div class="collapse navbar-collapse" id="navMain">
      <ul class="navbar-nav ms-auto align-items-lg-center">
        <% if(navUser != null){ %>
        <li class="nav-item"><a class="nav-link" href="<%=request.getContextPath()%>/RestaurantServlet">Restaurants</a></li>
        <li class="nav-item"><a class="nav-link" href="<%=request.getContextPath()%>/CartServlet">&#128722; Cart</a></li>
        <li class="nav-item"><a class="nav-link" href="<%=request.getContextPath()%>/OrderServlet?action=history">Orders</a></li>
        <li class="nav-item"><a class="nav-link" href="<%=request.getContextPath()%>/ProfileServlet"><%=navUser.getFullName()%></a></li>
        <li class="nav-item ms-lg-3">
          <a class="btn btn-light text-danger fw-semibold" href="<%=request.getContextPath()%>/LogoutServlet">Logout</a>
        </li>
        <% } else if(navAdmin) { %>
        <li class="nav-item"><a class="nav-link" href="<%=request.getContextPath()%>/AdminServlet">Dashboard</a></li>
        <li class="nav-item"><a class="nav-link" href="<%=request.getContextPath()%>/AdminServlet?action=restaurants">Restaurants</a></li>
        <li class="nav-item"><a class="nav-link" href="<%=request.getContextPath()%>/AdminServlet?action=orders">Orders</a></li>
        <li class="nav-item"><a class="nav-link" href="<%=request.getContextPath()%>/AdminServlet?action=users">Users</a></li>
        <li class="nav-item ms-lg-3">
          <a class="btn btn-light text-danger fw-semibold" href="<%=request.getContextPath()%>/LogoutServlet">Logout</a>
        </li>
        <% } else { %>
        <li class="nav-item"><a class="nav-link" href="<%=request.getContextPath()%>/LoginServlet">Login</a></li>
        <li class="nav-item"><a class="btn btn-light text-danger fw-semibold" href="<%=request.getContextPath()%>/RegisterServlet">Register</a></li>
        <% } %>
      </ul>
    </div>
  </div>
</nav>