<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Ошибка</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/styles.css">
</head>
<body>
    <div class="container error">
        <h1>Произошла ошибка</h1>
        <p>${error}</p>
        <a href="${pageContext.request.contextPath}/" class="button">На главную</a>
    </div>
</body>
</html>