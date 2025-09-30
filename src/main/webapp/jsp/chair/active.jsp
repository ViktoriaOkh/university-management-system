<%@ page import="model.Chair" %>
<%@ page import="java.util.List" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Активные дисциплины</title>
   <link rel="stylesheet" href="${pageContext.request.contextPath}/css/styles.css">
</head>
<body>

<%@ include file="/jsp/fragments/nav.jsp" %>

    <div class="container">
        <h1>Активные дисциплины (не удалённые)</h1>
        <a href="${pageContext.request.contextPath}/chair/list" class="button">Весь список дисциплин</a>
        <a href="${pageContext.request.contextPath}/chair/new" class="button">Изменения</a>
        
<table>
    <thead>
        <tr>
            <th>ID</th>
            <th>Название кафедры</th>
            <th>Краткое наименование</th>
            <th>ID факультета</th>
            <th>Действия</th>
        </tr>
    </thead>
    <tbody>
        <% 
            List<Chair> chairs = (List<Chair>) request.getAttribute("chairs");
            if (chairs != null) {
                for (Chair chair : chairs) { 
        %>
        <tr>
            <td><%= chair.getId() %></td>
            <td><%= chair.getNameChair() %></td>
            <td><%= chair.getShortNameChair() != null ? chair.getShortNameChair() : "-" %></td>
            <td><%= chair.getIdFaculty() %></td>
            <td>
                <!-- ВНИМАНИЕ: Проверьте эту строку -->
                <a href="chairs?action=edit&id=<%= chair.getId() %>">Редактировать</a>
                <a href="chairs?action=delete&id=<%= chair.getId() %>">Удалить</a>
            </td>
        </tr>
        <% 
                }
            }
        %>
    </tbody>
</table>
    </div>
     <script src="${pageContext.request.contextPath}/js/scripts.js"></script>
</body>
</html>