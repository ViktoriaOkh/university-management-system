<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Система управления учебными планами</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/styles.css">
</head>
<body>

<%@ include file="/jsp/fragments/nav.jsp" %>

<div class="container homepage">
    <h1 class="main-title">Система управления учебными планами</h1>
    <p class="subtitle">Эффективное управление образовательным процессом</p>

    <div class="features-grid">
        <!-- Первая строка: 2 карточки -->
        <div class="feature-card">
            <div>
                <h2>Учебные планы</h2>
                <p>Управление учебными программами и планами</p>
            </div>
            <a href="${pageContext.request.contextPath}/curriculum/new" class="btn btn-primary">Добавить учебный план</a>
        </div>

        <div class="feature-card">
            <div>
                <h2>Дисциплины</h2>
                <p>Редактирование списка дисциплин</p>
            </div>
            <a href="${pageContext.request.contextPath}/discipline/new" class="btn btn-primary">Добавить дисциплину</a>
        </div>

        <!-- Вторая строка: 2 карточки -->
        <div class="feature-card">
            <div>
                <h2>Кафедры</h2>
                <p>Управление кафедрами университета</p>
            </div>
            <a href="${pageContext.request.contextPath}/chair?action=new" class="btn btn-primary">Добавить кафедру</a>
        </div>

        <div class="feature-card">
            <div>
                <h2>Факультеты</h2>
                <p>Администрирование факультетов</p>
            </div>
            <a href="${pageContext.request.contextPath}/faculty/new" class="btn btn-primary">Добавить факультет</a>
        </div>
    </div>
</div>

<script src="${pageContext.request.contextPath}/js/scripts.js"></script>
</body>
</html>