<%@ page contentType="text/html;charset=UTF-8" %>
<%
    if (session.getAttribute("username") != null) {
        response.sendRedirect(request.getContextPath() + "/weather");
    } else {
        response.sendRedirect(request.getContextPath() + "/login");
    }
%>
