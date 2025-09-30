<%@ page import="model.Discipline" %>
<%@ page import="java.util.List" %>
<%@ page import="model.Curriculum" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Редактировать дисциплину</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/styles.css">
</head>
<body>

<%@ include file="/jsp/fragments/nav.jsp" %>

<div class="container">
    <h1>Редактировать дисциплину</h1>
    <% Discipline discipline = (Discipline) request.getAttribute("discipline"); %>
    
    <form action="${pageContext.request.contextPath}/discipline/update" method="post">
        <input type="hidden" name="id" value="<%= discipline.getId() %>">
        
        <div class="form-group">
            <label for="NameDiscipline">Название дисциплины:</label>
            <input type="text" id="NameDiscipline" name="NameDiscipline" 
                   value="<%= discipline.getNameDiscipline() != null ? discipline.getNameDiscipline() : "" %>" 
                   required class="form-control">
        </div>
        
        <div class="form-group">
            <label for="IdCurriculum">Учебный план:</label>
            <select id="IdCurriculum" name="IdCurriculum" required class="form-control">
                <% 
                List<Curriculum> curriculums = (List<Curriculum>) request.getAttribute("curriculums");
                if (curriculums != null) {
                    for (Curriculum curriculum : curriculums) { 
                %>
                    <option value="<%= curriculum.getId() %>" 
                            <%= curriculum.getId() == discipline.getIdCurriculum() ? "selected" : "" %>>
                        <%= curriculum.getNameCurriculum() != null ? curriculum.getNameCurriculum() : "Без названия" %> 
                        (<%= curriculum.getAcademicYear() != null ? curriculum.getAcademicYear() : "нет года" %>)
                    </option>
                <% 
                    }
                } else {
                %>
                    <option value="">Нет доступных учебных планов</option>
                <% } %>
            </select>
        </div>
        
        <div class="form-group">
            <label for="IdChair">Кафедра (ID):</label>
            <input type="text" id="IdChair" name="IdChair" 
                   value="<%= discipline.getIdChair() != 0 ? discipline.getIdChair() : "" %>" 
                   class="form-control" placeholder="Введите ID кафедры">
        </div>
        
        <div class="form-group">
            <label for="Course">Курс:</label>
            <select id="Course" name="Course" class="form-control">
                <option value="">Выберите курс</option>
                <option value="1" <%= "1".equals(discipline.getCourse()) ? "selected" : "" %>>1 курс</option>
                <option value="2" <%= "2".equals(discipline.getCourse()) ? "selected" : "" %>>2 курс</option>
                <option value="3" <%= "3".equals(discipline.getCourse()) ? "selected" : "" %>>3 курс</option>
                <option value="4" <%= "4".equals(discipline.getCourse()) ? "selected" : "" %>>4 курс</option>
                <option value="5" <%= "5".equals(discipline.getCourse()) ? "selected" : "" %>>5 курс</option>
                <option value="6" <%= "6".equals(discipline.getCourse()) ? "selected" : "" %>>6 курс</option>
            </select>
        </div>
        
        <div class="form-group">
            <label for="Semester">Семестр:</label>
            <select id="Semester" name="Semester" class="form-control">
                <option value="">Выберите семестр</option>
                <% for (int i = 1; i <= 12; i++) { %>
                    <option value="<%= i %>" <%= String.valueOf(i).equals(discipline.getSemester()) ? "selected" : "" %>>
                        <%= i %> семестр
                    </option>
                <% } %>
            </select>
        </div>
        
        <div class="form-group">
            <label for="Lecture">Количество лекций (часов):</label>
            <input type="text" id="Lecture" name="Lecture" 
                   value="<%= discipline.getLecture() != null ? discipline.getLecture() : "" %>" 
                   class="form-control" placeholder="Введите количество часов">
        </div>
        
        <div class="form-group">
            <label for="Laboratory">Количество лабораторных (часов):</label>
            <input type="text" id="Laboratory" name="Laboratory" 
                   value="<%= discipline.getLaboratory() != null ? discipline.getLaboratory() : "" %>" 
                   class="form-control" placeholder="Введите количество часов">
        </div>
        
        <div class="form-group">
            <label for="Practical">Количество практических занятий (часов):</label>
            <input type="text" id="Practical" name="Practical" 
                   value="<%= discipline.getPractical() != null ? discipline.getPractical() : "" %>" 
                   class="form-control" placeholder="Введите количество часов">
        </div>
        
        <div class="form-group">
            <label for="Examen">Экзамен:</label>
            <select id="Examen" name="Examen" class="form-control">
                <option value="нет" <%= "нет".equals(discipline.getExamen()) ? "selected" : "" %>>Нет</option>
                <option value="да" <%= "да".equals(discipline.getExamen()) ? "selected" : "" %>>Да</option>
            </select>
        </div>
        
        <div class="form-group">
            <label for="SetOff">Зачёт:</label>
            <select id="SetOff" name="SetOff" class="form-control">
                <option value="нет" <%= "нет".equals(discipline.getSetOff()) ? "selected" : "" %>>Нет</option>
                <option value="да" <%= "да".equals(discipline.getSetOff()) ? "selected" : "" %>>Да</option>
            </select>
        </div>
        
        <div class="form-actions">
            <button type="submit" class="btn btn-success">Обновить</button>
            <a href="${pageContext.request.contextPath}/discipline/list" class="btn btn-secondary">Отмена</a>
        </div>
    </form>
</div>

<script src="${pageContext.request.contextPath}/js/scripts.js"></script>
</body>
</html>