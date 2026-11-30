<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="com.name.app.HtmlUtil" %>
<!DOCTYPE html>
<html>
<head>
    <title>Admin</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/static/pages.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/static/nav.css">
</head>
<body>
    <%@ include file="nav.jspf" %>
    <div class="content">
        <h1>Admin dashboard</h1>

        <% List<String[]> users = (List<String[]>) request.getAttribute("users"); %>
        <% List<String[]> searches = (List<String[]>) request.getAttribute("searches"); %>

        <h2>Users (<%= users.size() %>)</h2>
        <table>
            <tr><th>Username</th><th>Role</th></tr>
            <% for (String[] user : users) { %>
                <tr>
                    <td><%= HtmlUtil.escape(user[0]) %></td>
                    <td><%= HtmlUtil.escape(user[1]) %></td>
                </tr>
            <% } %>
        </table>

        <h2>All weather searches (<%= searches.size() %>)</h2>
        <table>
            <tr><th>ID</th><th>Username</th><th>City</th><th>Temperature (&deg;C)</th></tr>
            <% for (String[] search : searches) { %>
                <tr>
                    <td><%= HtmlUtil.escape(search[0]) %></td>
                    <td><%= HtmlUtil.escape(search[1]) %></td>
                    <td><%= HtmlUtil.escape(search[2]) %></td>
                    <td><%= HtmlUtil.escape(search[3]) %></td>
                </tr>
            <% } %>
        </table>
    </div>
</body>
</html>
