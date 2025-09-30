<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Добавить Учебный план</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/styles.css">
</head>
<body>
    <%@ include file="/jsp/fragments/nav.jsp" %>
    <!-- остальной код -->

<div class="container">
    <h1>Добавить новый Учебный план</h1>
    
    <%-- Сообщения --%>
    <% if ("failed".equals(request.getParameter("error"))) { %>
        <div class="alert error">❌ Ошибка при сохранении данных!</div>
    <% } %>
    <% if ("exception".equals(request.getParameter("error"))) { %>
        <div class="alert error">❌ Ошибка сервера!</div>
    <% } %>
    
   <form action="${pageContext.request.contextPath}/curriculum/insert" method="post" onsubmit="return validateForm()">
        <div class="form-group">
            <label for="AcademicYear">Учебный год:</label>
            <input type="text" id="AcademicYear" name="AcademicYear" required class="form-control" 
                   placeholder="Например: 2023-2024">
        </div>
        <div class="form-group">
            <label for="Speciality">Направление подготовки:</label>
            <input type="text" id="Speciality" name="Speciality" required class="form-control" 
                   placeholder="Например: Информатика и вычислительная техника">
        </div>
        <div class="form-group">
            <label for="Qualification">Квалификация:</label>
            <select input type="text" id="Qualification" name="Qualification" required class="form-control">
                   
    <option value="">Выберите квалификацию</option>
    <option value="Бакалавр">Бакалавр</option>
    <option value="Специалист">Специалист</option>
    <option value="Магистр">Магистр</option>
    <option value="Аспирант">Аспирант</option>
    <option value="Докторант">Докторант</option>
</select>
        </div>
        <div class="form-group">
            <label for="FormEducation">Форма обучения:</label>
            <select id="FormEducation" name="FormEducation" required class="form-control">
                <option value="">Выберите форму обучения</option>
                <option value="Очная">Очная</option>
                <option value="Заочная">Заочная</option>
                <option value="Очно-заочная">Очно-заочная</option>
            </select>
        </div>
        <div class="form-group">
            <label for="NameCurriculum">Имя плана:</label>
            <input type="text" id="NameCurriculum" name="NameCurriculum" required class="form-control" 
                   placeholder="Например: План ИВТ-2023">
        </div>
        <div class="form-group">
            <label for="Course">Курс обучения:</label>
            <select id="Course" name="Course" required class="form-control">
                <option value="">Выберите курс</option>
                <option value="1">1 курс</option>
                <option value="2">2 курс</option>
                <option value="3">3 курс</option>
                <option value="4">4 курс</option>
                <option value="5">5 курс</option>
                <option value="6">6 курс</option>
            </select>
        </div>
        <div class="form-actions">
            <button type="submit" class="button">Сохранить</button>
            <a href="${pageContext.request.contextPath}/curriculum" class="button cancel">Отмена</a>
        </div>
    </form>
</div>

<script>
function validateForm() {
    const academicYear = document.getElementById('AcademicYear').value;
    const speciality = document.getElementById('Speciality').value;  // Исправлено specialuty на speciality
    const formEducation = document.getElementById('FormEducation').value;
    const course = document.getElementById('Course').value;
    
    console.log('Отправка формы с данными:');
    console.log('- AcademicYear:', academicYear);
    console.log('- Speciality:', speciality);
    console.log('- FormEducation:', formEducation);
    console.log('- Course:', course);
    
    // Проверка формата учебного года
    if (!/^\d{4}-\d{4}$/.test(academicYear)) {
        alert('Учебный год должен быть в формате: ГГГГ-ГГГГ (например: 2023-2024)');
        return false;
    }
    
    return true;
}
</script>

</body>
</html>