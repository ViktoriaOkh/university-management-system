<%@ page import="java.util.List" %>
<%@ page import="model.Curriculum" %>
<%@ page import="model.Chair" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Добавить дисциплину</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/styles.css">
    <link href="https://fonts.googleapis.com/css2?family=Inter:wght@300;400;500&display=swap" rel="stylesheet">
</head>
<body>
    <%@ include file="/jsp/fragments/nav.jsp" %>
    
    <div class="container">
        <div class="page-header">
            <h1 class="page-title">Добавить дисциплину</h1>
            <div class="action-buttons">
                <a href="${pageContext.request.contextPath}/discipline/list" class="btn btn-outline">← Назад к списку</a>
            </div>
        </div>

        <%-- Сообщения об ошибках --%>
        <% String error = request.getParameter("error"); %>
        <% if (error != null && !error.isEmpty()) { %>
            <div style="background: #f8d7da; color: #721c24; padding: 1rem; border-radius: 2px; margin-bottom: 2rem;">
                Ошибка: <%= error %>
            </div>
        <% } %>

        <div class="form-container">
            <form action="${pageContext.request.contextPath}/discipline/insert" method="post" onsubmit="return validateForm()">
                
                <!-- Основная информация -->
                <div class="form-group">
                    <label for="NameDiscipline" class="form-label">Наименование дисциплины *</label>
                    <input type="text" id="NameDiscipline" name="NameDiscipline" required 
                           class="form-control" placeholder="Введите полное название дисциплины">
                </div>

                <!-- Учебный план и Кафедра -->
                <div style="display: grid; grid-template-columns: 1fr 1fr; gap: 1.5rem;">
                    <div class="form-group">
                        <label for="IdCurriculum" class="form-label">Учебный план *</label>
                        <select id="IdCurriculum" name="IdCurriculum" required class="form-control">
                            <option value="">-- Выберите учебный план --</option>
                            <% 
                                List<Curriculum> curriculums = (List<Curriculum>) request.getAttribute("curriculums");
                                if (curriculums != null) {
                                    for (Curriculum curriculum : curriculums) {
                            %>
                                <option value="<%= curriculum.getId() %>">
                                    <%= curriculum.getNameCurriculum() %> (<%= curriculum.getAcademicYear() %>)
                                </option>
                            <% 
                                    }
                                }
                            %>
                        </select>
                    </div>

                    <div class="form-group">
                        <label for="IdChair" class="form-label">Кафедра *</label>
                        <select id="IdChair" name="IdChair" required class="form-control">
                            <option value="">-- Выберите кафедру --</option>
                            <% 
                                List<Chair> chairs = (List<Chair>) request.getAttribute("chairs");
                                if (chairs != null) {
                                    for (Chair chair : chairs) {
                            %>
                                <option value="<%= chair.getId() %>">
                                    <%= chair.getNameChair() %>
                                </option>
                            <% 
                                    }
                                }
                            %>
                        </select>
                    </div>
                </div>

                <!-- Курс и Семестр -->
                <div style="display: grid; grid-template-columns: 1fr 1fr; gap: 1.5rem;">
                    <div class="form-group">
                        <label for="Course" class="form-label">Курс</label>
                        <select id="Course" name="Course" class="form-control">
                            <option value="">-- Выберите курс --</option>
                            <option value="1">1 курс</option>
                            <option value="2">2 курс</option>
                            <option value="3">3 курс</option>
                            <option value="4">4 курс</option>
                            <option value="5">5 курс</option>
                            <option value="6">6 курс</option>
                        </select>
                    </div>

                    <div class="form-group">
                        <label for="Semester" class="form-label">Семестр</label>
                        <select id="Semester" name="Semester" class="form-control">
                            <option value="">-- Выберите семестр --</option>
                            <% for (int i = 1; i <= 12; i++) { %>
                                <option value="<%= i %>"><%= i %> семестр</option>
                            <% } %>
                        </select>
                    </div>
                </div>

                <!-- Часы занятий -->
                <div style="display: grid; grid-template-columns: 1fr 1fr 1fr; gap: 1.5rem;">
                    <div class="form-group">
                        <label for="Lecture" class="form-label">Лекции (часы)</label>
                        <input type="number" id="Lecture" name="Lecture" 
                               class="form-control" placeholder="0" min="0" max="500">
                    </div>

                    <div class="form-group">
                        <label for="Laboratory" class="form-label">Лабораторные (часы)</label>
                        <input type="number" id="Laboratory" name="Laboratory" 
                               class="form-control" placeholder="0" min="0" max="500">
                    </div>

                    <div class="form-group">
                        <label for="Practical" class="form-label">Практические (часы)</label>
                        <input type="number" id="Practical" name="Practical" 
                               class="form-control" placeholder="0" min="0" max="500">
                    </div>
                </div>

                <!-- Форма аттестации -->
                <div style="display: grid; grid-template-columns: 1fr 1fr; gap: 1.5rem;">
                    <div class="form-group">
                        <label for="Examen" class="form-label">Экзамен</label>
                        <select id="Examen" name="Examen" class="form-control">
                            <option value="нет">Нет</option>
                            <option value="да">Да</option>
                        </select>
                    </div>

                    <div class="form-group">
                        <label for="SetOff" class="form-label">Зачёт</label>
                        <select id="SetOff" name="SetOff" class="form-control">
                            <option value="нет">Нет</option>
                            <option value="да">Да</option>
                        </select>
                    </div>
                </div>

                <!-- Кнопки -->
                <div class="form-actions">
                    <button type="submit" class="btn">Сохранить дисциплину</button>
                    <a href="${pageContext.request.contextPath}/discipline/list" class="btn btn-outline">Отмена</a>
                </div>
            </form>
        </div>
    </div>

    <script>
    function validateForm() {
        const name = document.getElementById('NameDiscipline').value;
        const curriculum = document.getElementById('IdCurriculum').value;
        const chair = document.getElementById('IdChair').value;
        
        if (!name.trim()) {
            alert('Введите название дисциплины');
            return false;
        }
        
        if (!curriculum) {
            alert('Выберите учебный план');
            return false;
        }
        
        if (!chair) {
            alert('Выберите кафедру');
            return false;
        }
        
        return true;
    }
    
    // Логирование данных формы для отладки
    document.querySelector('form').addEventListener('submit', function(e) {
        console.log('Отправка данных дисциплины:');
        console.log('Название:', document.getElementById('NameDiscipline').value);
        console.log('Учебный план:', document.getElementById('IdCurriculum').value);
        console.log('Кафедра:', document.getElementById('IdChair').value);
        console.log('Курс:', document.getElementById('Course').value);
        console.log('Семестр:', document.getElementById('Semester').value);
    });
    </script>
</body>
</html>