<%@ page contentType="text/html;charset=UTF-8" language="java" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Добавить факультет</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/styles.css">
    <link href="https://fonts.googleapis.com/css2?family=Inter:wght@300;400;500&display=swap" rel="stylesheet">
</head>
<body>
    <%@ include file="/jsp/fragments/nav.jsp" %>
    
    <div class="container form-page-container">
        <h1 class="form-page-title">Добавить новый факультет</h1>
        
        
        <div class="form-container">
           <form action="${pageContext.request.contextPath}/faculty/insert" method="post">
    <div class="form-group required">
        <label for="NameFaculty">Наименование факультета *</label>
        <input type="text" id="NameFaculty" name="NameFaculty" required class="form-control" 
               placeholder="Введите полное название факультета" value="Тестовый факультет">
    </div>
    
    <div class="form-group">
        <label for="ShortNameFaculty">Краткое наименование факультета</label>
        <input type="text" id="ShortNameFaculty" name="ShortNameFaculty" class="form-control" 
               placeholder="Введите сокращенное название" value="ТФ">
    </div>
    
    <div class="form-actions">
        <button type="submit" class="btn btn-success">Сохранить факультет</button>
        <a href="${pageContext.request.contextPath}/faculty/list" class="btn btn-secondary">Отмена</a>
    </div>
</form>
        </div>
    </div>
</body>
</html>