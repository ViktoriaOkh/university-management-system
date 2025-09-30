<%@ page contentType="text/html;charset=UTF-8" language="java" pageEncoding="UTF-8"%>
<nav class="navbar">
    <div class="nav-container">
        <div class="nav-brand">
            <a href="${pageContext.request.contextPath}/">Учебные планы</a>
        </div>
        
        <div class="nav-menu">
            <!-- ИСПРАВЛЕННЫЕ ССЫЛКИ -->
           <a href="${pageContext.request.contextPath}/curriculum" class="nav-link">Учебные планы</a>
            <a href="${pageContext.request.contextPath}/discipline/list" class="nav-link">Дисциплины</a>
            <a href="${pageContext.request.contextPath}/chair?action=list" class="nav-link">Кафедры</a>
            <a href="${pageContext.request.contextPath}/faculty/list" class="nav-link">Факультеты</a>
        </div>
        
        <div class="nav-user">
            <span>Администратор Охоян Виктория</span>
        </div>
    </div>
</nav>