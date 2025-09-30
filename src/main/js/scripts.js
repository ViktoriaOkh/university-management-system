function cancelAction() {
    window.location.href = '${pageContext.request.contextPath}/list'; // замените на нужный URL
}

function confirmDelete(formId) {
    if (confirm('Вы уверены, что хотите удалить эту запись?')) {
        document.getElementById(formId).submit();
    }
}

function editItem(editUrl) {
    window.location.href = editUrl;
}

function saveForm(formId) {
    document.getElementById(formId).submit();
}
function cancelAction() {
    window.location.href = '${pageContext.request.contextPath}/faculty/list';
}
// scripts.js - базовые функции для работы с формами

function confirmAction(message) {
    return confirm(message || 'Вы уверены, что хотите выполнить это действие?');
}

function cancelAction() {
    if (confirm('Вы уверены, что хотите отменить изменения?')) {
        window.history.back();
    }
}

function saveForm(formId) {
    const form = document.getElementById(formId);
    if (form) {
        form.submit();
    }
}
// Анимация для карточек на главной странице
document.addEventListener('DOMContentLoaded', function() {
    const cards = document.querySelectorAll('.feature-card');
    
    cards.forEach((card, index) => {
        card.style.animationDelay = (index * 0.1) + 's';
    });
    
    // Параллакс эффект для фона
    window.addEventListener('scroll', function() {
        const scrolled = window.pageYOffset;
        const parallax = document.querySelector('.homepage-container');
        if (parallax) {
            parallax.style.transform = `translateY(${scrolled * 0.1}px)`;
        }
    });
});

// Валидация форм
document.addEventListener('DOMContentLoaded', function() {
    const forms = document.querySelectorAll('form');
    
    forms.forEach(form => {
        form.addEventListener('submit', function(e) {
            const requiredFields = form.querySelectorAll('[required]');
            let valid = true;
            
            requiredFields.forEach(field => {
                if (!field.value.trim()) {
                    valid = false;
                    field.style.borderColor = '#e74c3c';
                } else {
                    field.style.borderColor = '';
                }
            });
            
            if (!valid) {
                e.preventDefault();
                alert('Пожалуйста, заполните все обязательные поля');
            }
        });
    });
});