<%@ page import="model.Faculty" %>
<%@ page import="java.util.List" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%
System.out.println("=== listf.jsp LOADED ===");
List<Faculty> faculties = (List<Faculty>) request.getAttribute("faculties");
System.out.println("In listf.jsp - faculties: " + faculties);
if (faculties != null) {
    System.out.println("In listf.jsp - faculties size: " + faculties.size());
}
%>
<!DOCTYPE html>
<html>
<head>
    <title>Список факультетов</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/styles.css">
</head>
<body>
    <%@ include file="/jsp/fragments/nav.jsp" %>

    <div class="container">
        <h1>Список факультетов</h1>
        
        <div style="margin-bottom: 20px;">
            <a href="${pageContext.request.contextPath}/faculty/new" class="button">Добавить новый факультет</a>
            
        </div>
        
        <% 
        if (faculties != null && !faculties.isEmpty()) { 
        %>
            <table>
                <tr>
                    <th>ID</th>
                    <th>Наименование факультета</th>
                    <th>Краткое наименование</th>
                    <th>Действия</th>
                </tr>
                <% for (Faculty faculty : faculties) { %>
                    <tr>
                        <td><%= faculty.getId() %></td>
                        <td><%= faculty.getNameFaculty() %></td>
                        <td><%= faculty.getShortNameFaculty() %></td>
                        <td>
                            <a href="${pageContext.request.contextPath}/faculty/edit?id=<%= faculty.getId() %>" class="button">Редактировать</a>
                            <form action="${pageContext.request.contextPath}/faculty/delete" method="post" style="display: inline;">
                                <input type="hidden" name="id" value="<%= faculty.getId() %>">
                                <button type="submit" class="button delete" 
                                        onclick="return confirm('Вы уверены, что хотите удалить этот факультет?')">
                                    Удалить
                                </button>
                            </form>
                        </td>
                    </tr>
                <% } %>
            </table>
        <% } else { %>
            <p>Нет данных для отображения</p>
        <% } %>
    </div>
</body>
</html>