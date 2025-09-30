<%@ page import="java.util.List" %>
<%@ page import="model.Faculty" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Добавить кафедру</title>
   <link rel="stylesheet" href="${pageContext.request.contextPath}/css/styles.css">
</head>
<body>

<%@ include file="/jsp/fragments/nav.jsp" %>

<div class="container">
    <h1>Добавить новую кафедру</h1>
    
    <% String error = (String) request.getAttribute("error");
       if (error != null) { %>
        <div class="error-message"><%= error %></div>
    <% } %>
    
    <form action="${pageContext.request.contextPath}/chair/insert" method="post">
        <div class="form-group">
            <label for="IdFaculty">Факультет:</label>
            <select id="IdFaculty" name="IdFaculty" required class="form-control">
                <option value="">-- Выберите факультет --</option>
                <% 
                    List<Faculty> faculties = (List<Faculty>) request.getAttribute("faculties");
                    if (faculties != null) {
                        for (Faculty faculty : faculties) {
                %>
                    <option value="<%= faculty.getId() %>">
                        ID: <%= faculty.getId() %> - <%= faculty.getNameFaculty() %>
                    </option>
                <% }} %>
            </select>
        </div>
        
        <div class="form-group">
            <label for="NameChair">Название кафедры:</label>
            <input type="text" id="NameChair" name="NameChair" required 
                   class="form-control" placeholder="Введите название">
        </div>
        
        <div class="form-group">
            <label for="ShortNameChair">Краткое название:</label>
            <input type="text" id="ShortNameChair" name="ShortNameChair" 
                   class="form-control" placeholder="Введите краткое название">
        </div>
        
        <div class="form-actions">
            <button type="submit" class="button">Сохранить</button>
            <a href="${pageContext.request.contextPath}/chair/list" class="button">Отмена</a>
        </div>
    </form>
</div>
</body>
</html>