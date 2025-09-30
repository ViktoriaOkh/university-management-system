<%@ page import="model.Chair" %>
<%@ page import="java.util.List" %>
<%@ page import="model.Faculty" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Редактировать кафедру</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/styles.css">
</head>
<body>

<%@ include file="/jsp/fragments/nav.jsp" %>

<div class="container">
    <h1>Редактировать кафедру</h1>
    <% Chair chair = (Chair) request.getAttribute("chair"); %>
    
    <!-- ИСПРАВЛЕННЫЙ ACTION - использует /chair вместо /chairs -->
    <form action="${pageContext.request.contextPath}/chair" method="post">
        <input type="hidden" name="action" value="update">
        <input type="hidden" name="id" value="<%= chair.getId() %>">
        
        <div class="form-group">
            <label for="IdFaculty">Факультет:</label>
            <select id="IdFaculty" name="IdFaculty" required class="form-control">
                <% List<Faculty> faculties = (List<Faculty>) request.getAttribute("faculties");
                   for (Faculty faculty : faculties) { %>
                    <option value="<%= faculty.getId() %>" 
                            <%= faculty.getId() == chair.getIdFaculty() ? "selected" : "" %>>
                        <%= faculty.getNameFaculty() %> (ID: <%= faculty.getId() %>)
                    </option>
                <% } %>
            </select>
        </div>
        
        <div class="form-group">
            <label for="NameChair">Название кафедры:</label>
            <input type="text" id="NameChair" name="NameChair" 
                   value="<%= chair.getNameChair() != null ? chair.getNameChair() : "" %>" 
                   required class="form-control">
        </div>
        
        <div class="form-group">
            <label for="ShortNameChair">Краткое название:</label>
            <input type="text" id="ShortNameChair" name="ShortNameChair" 
                   value="<%= chair.getShortNameChair() != null ? chair.getShortNameChair() : "" %>" 
                   class="form-control">
        </div>
        
        <div class="form-actions">
            <button type="submit" class="btn btn-success">Обновить</button>
            <a href="${pageContext.request.contextPath}/chair?action=list" class="btn btn-secondary">Отмена</a>
        </div>
    </form>
</div>

<script>
// Отладочный скрипт
console.log("=== DEBUG ===");
console.log("Form action:", document.querySelector('form').action);
console.log("Context path: '${pageContext.request.contextPath}'");
</script>

</body>
</html>