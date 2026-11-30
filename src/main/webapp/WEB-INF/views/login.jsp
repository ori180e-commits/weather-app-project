<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>Login</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/static/pages.css">
</head>
<body class="center">
    <div class="login-box">
        <h1>Log in</h1>

        <form method="post" action="${pageContext.request.contextPath}/login">
            <label>Username</label>
            <input type="text" name="username" required>

            <label>Password</label>
            <input type="password" name="password" required>

            <button type="submit">Log in</button>
        </form>

        <% if (request.getAttribute("error") != null) { %>
            <div class="error"><%= request.getAttribute("error") %></div>
        <% } %>

        <div class="switch">No account? <a href="${pageContext.request.contextPath}/register">Register</a></div>
    </div>
</body>
</html>
