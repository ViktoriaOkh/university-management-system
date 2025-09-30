<%@ page import="model.Chair" %>
<%@ page import="java.util.List" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Список кафедр</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/styles.css">
</head>
<body>

<%@ include file="/jsp/fragments/nav.jsp" %>

<div class="container">
    <h1>Список кафедр</h1>
   <a href="${pageContext.request.contextPath}/chair?action=new" class="button">Добавить кафедру</a>
    
    <table>
        <tr>
            <th>ID</th>
            <th>ID Факультета</th>
            <th>Название кафедры</th>
            <th>Краткое название</th>
            <th>Действия</th>
        </tr>
        <% 
            List<Chair> chairs = (List<Chair>) request.getAttribute("chairs");
            if (chairs != null && !chairs.isEmpty()) {
                for (Chair chair : chairs) {
        %>
            <tr>
                <td><%= chair.getId() %></td>
                <td><%= chair.getIdFaculty() %></td>
                <td><%= chair.getNameChair() != null ? chair.getNameChair() : "" %></td>
                <td><%= chair.getShortNameChair() != null ? chair.getShortNameChair() : "" %></td>
                <td>
                    <!-- ИСПРАВЛЕННЫЕ ССЫЛКИ -->
                   <a href="${pageContext.request.contextPath}/chair?action=edit&id=<%= chair.getId() %>" class="button">Редактировать</a>
<form action="${pageContext.request.contextPath}/chair?action=delete" method="post" style="display: inline;">
                    
                        <input type="hidden" name="id" value="<%= chair.getId() %>">
                        <button type="submit" class="button delete" 
                                onclick="return confirm('Вы уверены, что хотите удалить эту кафедру?')">
                            Удалить
                        </button>
                    </form>
                </td>
            </tr>
        <% 
                }
            } else {
        %>
            <tr>
                <td colspan="5" style="text-align: center;">Нет данных для отображения</td>
            </tr>
        <% } %>
    </table>
</div>

<script src="${pageContext.request.contextPath}/js/scripts.js"></script>
</body>
</html>