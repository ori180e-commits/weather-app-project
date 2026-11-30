<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="java.util.List" %>
<!DOCTYPE html>
<html>
<head>
    <title>Popular cities</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/static/pages.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/static/nav.css">
</head>
<body>
    <%@ include file="nav.jspf" %>
    <div class="content">
        <h1>Most searched cities (all users)</h1>

        <% List<String[]> rows = (List<String[]>) request.getAttribute("rows"); %>

        <table>
            <tr><th>City</th><th>Searches</th></tr>
            <% for (String[] row : rows) { %>
                <tr>
                    <td><%= row[0] %></td>
                    <td><%= row[1] %></td>
                </tr>
            <% } %>
        </table>
    </div>
</body>
</html>
