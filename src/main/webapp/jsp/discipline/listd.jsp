<%@ page contentType="text/html;charset=UTF-8" language="java" pageEncoding="UTF-8"%>
<%@ page import="model.Discipline" %>
<%@ page import="java.util.List" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Дисциплины</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/styles.css">
</head>
<body>
    <%@ include file="/jsp/fragments/nav.jsp" %>

    <div class="container">
        <div class="page-header">
            <h1 class="page-title">Дисциплины</h1>
            <div class="action-buttons">
                <a href="${pageContext.request.contextPath}/discipline/new" class="btn">Добавить дисциплину</a>
            </div>
        </div>

        <div class="table-container">
            <table class="data-table">
                <thead>
                    <tr>
                        <th>ID</th>
                        <th>Название</th>
                        <th>Учебный план</th>
                        <th>Кафедра</th>
                        <th>Курс</th>
                        <th>Семестр</th>
                        <th>Лекции</th>
                        <th>Лаб. работы</th>
                        <th>Практика</th>
                        <th>Экзамен</th>
                        <th>Зачёт</th>
                        <th>Действия</th>
                    </tr>
                </thead>
                <tbody>
                    <% 
                    List<Discipline> disciplines = (List<Discipline>) request.getAttribute("disciplines");
                    if (disciplines != null && !disciplines.isEmpty()) {
                        for (Discipline discipline : disciplines) {
                    %>
                    <tr>
                        <td><%= discipline.getId() %></td>
                        <td><%= discipline.getNameDiscipline() %></td>
                        <td><%= discipline.getIdCurriculum() %></td>
                        <td><%= discipline.getIdChair() %></td>
                        <td><%= discipline.getCourse() != null ? discipline.getCourse() : "-" %></td>
                        <td><%= discipline.getSemester() != null ? discipline.getSemester() : "-" %></td>
                        <td><%= discipline.getLecture() != null ? discipline.getLecture() : "0" %></td>
                        <td><%= discipline.getLaboratory() != null ? discipline.getLaboratory() : "0" %></td>
                        <td><%= discipline.getPractical() != null ? discipline.getPractical() : "0" %></td>
                        <td><%= "да".equals(discipline.getExamen()) ? "Да" : "Нет" %></td>
                        <td><%= "да".equals(discipline.getSetOff()) ? "Да" : "Нет" %></td>
                        <td>
                            <div class="table-actions">
                                <a href="${pageContext.request.contextPath}/discipline/edit?id=<%= discipline.getId() %>" 
                                   class="action-btn edit">Изменить</a>
                                <form action="${pageContext.request.contextPath}/discipline/delete" method="post" style="display: inline;">
                                    <input type="hidden" name="id" value="<%= discipline.getId() %>">
                                    <button type="submit" class="action-btn delete" 
                                            onclick="return confirm('Удалить дисциплину?')">Удалить</button>
                                </form>
                            </div>
                        </td>
                    </tr>
                    <% 
                        }
                    } else {
                    %>
                    <tr>
                        <td colspan="12" class="empty-table">
                            <p>Нет данных о дисциплинах</p>
                            <a href="${pageContext.request.contextPath}/discipline/new" class="btn btn-outline">Добавить первую дисциплину</a>
                        </td>
                    </tr>
                    <% } %>
                </tbody>
            </table>
        </div>
    </div>
</body>
</html>