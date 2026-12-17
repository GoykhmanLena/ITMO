<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Конфликт данных</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/static/css/style.css">
</head>
<body style="padding: 40px; text-align: center;">
    <h1 style="color: #b91c1c;">Конфликт данных (Ошибка транзакции)</h1>
    <p style="font-size: 1.2em;">${error}</p>
    <a href="${pageContext.request.contextPath}/movies" class="btn btn-primary" style="margin-top: 20px;">Вернуться к списку фильмов</a>
</body>
</html>
