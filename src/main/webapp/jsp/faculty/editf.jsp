<%@ page import="model.Faculty" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Редактировать факультет</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/styles.css">
</head>
<body>

<%@ include file="/jsp/fragments/nav.jsp" %>

    <div class="container">
        <h1>Редактировать факультет</h1>
        <% Faculty faculty = (Faculty) request.getAttribute("faculty"); %>
        <form action="${pageContext.request.contextPath}/faculty/update" method="post">
            <input type="hidden" name="id" value="<%= faculty.getId() %>">
            <div class="form-group">
                <label for="NameFaculty">Наименование факультета:</label>
                <input type="text" id="NameFaculty" name="NameFaculty" 
                       value="<%= faculty.getNameFaculty() %>" required class="form-control">
            </div>
            <div class="form-group">
                <label for="ShortNameFaculty">Краткое наименование факультета:</label>
                <input type="text" id="ShortNameFaculty" name="ShortNameFaculty" 
                       value="<%= faculty.getShortNameFaculty() %>" class="form-control">
            </div>
            
            <div class="form-actions">
                <button type="submit" class="button">Обновить</button>
               <a href="${pageContext.request.contextPath}/faculty?action=list" class="btn btn-secondary">Отмена</a>
            </div>
        </form>
    </div>
      <script src="${pageContext.request.contextPath}/js/scripts.js"></script>
</body>
</html>