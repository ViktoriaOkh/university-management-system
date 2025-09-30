<%@ page contentType="text/html;charset=UTF-8" language="java" pageEncoding="UTF-8"%>
<%@ page import="model.Curriculum" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Редактировать учебный план</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/styles.css">
</head>
<body>
    <%@ include file="/jsp/fragments/nav.jsp" %>
    
    <div class="container">
        <h1>Редактировать учебный план</h1>
        
        <% Curriculum curriculum = (Curriculum) request.getAttribute("curriculum"); %>
        <% System.out.println("JSP: Editing curriculum ID = " + curriculum.getId()); %>
        
        <form action="${pageContext.request.contextPath}/curriculum/update" method="post">
            <!-- ВАЖНО: скрытое поле с ID -->
            <input type="hidden" name="id" value="<%= curriculum.getId() %>">
            
            <div class="form-group">
                <label for="AcademicYear">Учебный год:</label>
                <input type="text" id="AcademicYear" name="AcademicYear" 
                       value="<%= curriculum.getAcademicYear() %>" required class="form-control">
            </div>
            
            <div class="form-group">
                <label for="Speciality">Направление подготовки:</label>
                <input type="text" id="Speciality" name="Speciality" 
                       value="<%= curriculum.getSpeciality() %>" required class="form-control">
            </div>
            
            <div class="form-group">
                <label for="Qualification">Квалификация:</label>
                <select id="Qualification" name="Qualification" required class="form-control">
                    <option value="Бакалавр" <%= "Бакалавр".equals(curriculum.getQualification()) ? "selected" : "" %>>Бакалавр</option>
                    <option value="Магистр" <%= "Магистр".equals(curriculum.getQualification()) ? "selected" : "" %>>Магистр</option>
                    <option value="Специалист" <%= "Специалист".equals(curriculum.getQualification()) ? "selected" : "" %>>Специалист</option>
                </select>
            </div>
            
            <div class="form-group">
                <label for="FormEducation">Форма обучения:</label>
                <select id="FormEducation" name="FormEducation" required class="form-control">
                    <option value="Очная" <%= "Очная".equals(curriculum.getFormEducation()) ? "selected" : "" %>>Очная</option>
                    <option value="Заочная" <%= "Заочная".equals(curriculum.getFormEducation()) ? "selected" : "" %>>Заочная</option>
                    <option value="Очно-заочная" <%= "Очно-заочная".equals(curriculum.getFormEducation()) ? "selected" : "" %>>Очно-заочная</option>
                </select>
            </div>
            
            <div class="form-group">
                <label for="NameCurriculum">Название плана:</label>
                <input type="text" id="NameCurriculum" name="NameCurriculum" 
                       value="<%= curriculum.getNameCurriculum() %>" required class="form-control">
            </div>
            
            <div class="form-group">
                <label for="Course">Курс:</label>
                <input type="number" id="Course" name="Course" 
                       value="<%= curriculum.getCourse() != null ? curriculum.getCourse() : "" %>" 
                       class="form-control" min="1" max="6">
            </div>
            
            <div class="form-actions">
                <button type="submit" class="btn btn-success">Обновить</button>
                <a href="${pageContext.request.contextPath}/curriculum/list" class="btn btn-secondary">Отмена</a>
            </div>
        </form>
    </div>
</body>
</html>