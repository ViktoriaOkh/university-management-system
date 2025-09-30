<%@ page contentType="text/html;charset=UTF-8" language="java" pageEncoding="UTF-8"%>
<%@ page import="model.Curriculum" %>
<%@ page import="java.util.List" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Список учебных планов</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/styles.css">
</head>
<body>
    <%@ include file="/jsp/fragments/nav.jsp" %>

    <div class="container">
        <div class="page-header">
            <h1 class="page-title">Список учебного плана</h1>
            <div class="action-buttons">
                <a href="${pageContext.request.contextPath}/curriculum/new" class="btn">Добавить новый учебный план</a>
            </div>
        </div>

        <div class="table-container">
            <table class="data-table">
                <thead>
                    <tr>
                        <th>ID</th>
                        <th>Учебный год</th>
                        <th>Направление подготовки</th>
                        <th>Квалификация</th>
                        <th>Форма обучения</th>
                        <th>Название плана</th>
                        <th>Курс</th>
                        <th>Действия</th>
                    </tr>
                </thead>
                <tbody>
                    <% 
                    List<Curriculum> curriculums = (List<Curriculum>) request.getAttribute("curriculums");
                    System.out.println("DEBUG: curriculums list size = " + (curriculums != null ? curriculums.size() : "null"));
                    
                    if (curriculums != null && !curriculums.isEmpty()) {
                        for (Curriculum curriculum : curriculums) {
                            System.out.println("DEBUG: Processing curriculum ID = " + curriculum.getId());
                    %>
                    <tr>
                        <td><%= curriculum.getId() %></td>
                        <td><%= curriculum.getAcademicYear() %></td>
                        <td><%= curriculum.getSpeciality() %></td>
                        <td><%= curriculum.getQualification() %></td>
                        <td><%= curriculum.getFormEducation() %></td>
                        <td><%= curriculum.getNameCurriculum() %></td>
                        <td><%= curriculum.getCourse() != null ? curriculum.getCourse() : "-" %></td>
                        <td>
                            <div class="table-actions">
                                <a href="${pageContext.request.contextPath}/curriculum/edit?id=<%= curriculum.getId() %>" 
                                   class="action-btn edit">Редактировать</a>
                                <form action="${pageContext.request.contextPath}/curriculum/delete" method="post" style="display: inline;">
                                    <input type="hidden" name="id" value="<%= curriculum.getId() %>">
                                    <button type="submit" class="action-btn delete" 
                                            onclick="return confirm('Удалить учебный план?')">Удалить</button>
                                </form>
                            </div>
                        </td>
                    </tr>
                    <% 
                        }
                    } else {
                    %>
                    <tr>
                        <td colspan="8" class="empty-table">
                            <p>Нет данных о учебных планах</p>
                            <a href="${pageContext.request.contextPath}/curriculum/new" class="btn btn-outline">Добавить первый учебный план</a>
                        </td>
                    </tr>
                    <% } %>
                </tbody>
            </table>
        </div>
    </div>
</body>
</html>