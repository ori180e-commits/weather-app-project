<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Weather</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/static/style.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/static/nav.css">
    <script>const contextPath = "<%= request.getContextPath() %>";</script>
    <script src="${pageContext.request.contextPath}/static/weather.js" defer></script>
</head>
<body>
    <%@ include file="nav.jspf" %>

    <video class="videoBackground" autoplay muted loop playsinline>
        <source src="${pageContext.request.contextPath}/static/background_videos/welcome_page.mp4" type="video/mp4">
    </video>

    <form class="weatherForm">
        <input type="text" class="cityInput" placeholder="Enter city">
        <button type="submit">Get weather</button>
        <div class="card" style="display: none;"></div>
    </form>
    <br>
    <br>
</body>
</html>
