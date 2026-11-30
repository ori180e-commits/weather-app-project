<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>Register</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/static/pages.css">
</head>
<body class="center">
    <div class="login-box">
        <h1>Register</h1>

        <form method="post" action="${pageContext.request.contextPath}/register">
            <label>Username</label>
            <input type="text" name="username" required>

            <label>Password</label>
            <input type="password" name="password" required>

            <button type="submit">Register</button>
        </form>

        <% if (request.getAttribute("error") != null) { %>
            <div class="error"><%= request.getAttribute("error") %></div>
        <% } %>

        <div class="switch">Have an account? <a href="${pageContext.request.contextPath}/login">Log in</a></div>
    </div>
</body>
</html>
