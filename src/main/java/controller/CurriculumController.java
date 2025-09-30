package controller;

import dao.CurriculumDAO;
import model.Curriculum;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

@WebServlet("/curriculum/*")
public class CurriculumController extends HttpServlet {
    private CurriculumDAO curriculumDAO;

    public void init() {
        curriculumDAO = new CurriculumDAO();
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        doGet(request, response);
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String action = request.getPathInfo();

        try {
            if (action == null) {
                listCurriculums(request, response);
                return;
            }

            switch (action) {
                case "/new":
                    showNewForm(request, response);
                    break;
                case "/insert":
                    insertCurriculum(request, response);
                    break;
                case "/delete":
                    deleteCurriculum(request, response);
                    break;
                case "/edit":
                    showEditForm(request, response);
                    break;
                case "/update":
                    updateCurriculum(request, response);
                    break;
                case "/list":
                    listCurriculums(request, response);
                    break;
                default:
                    listCurriculums(request, response);
                    break;
            }
        } catch (SQLException ex) {
            throw new ServletException(ex);
        }
    }

    private void listCurriculums(HttpServletRequest request, HttpServletResponse response) 
            throws SQLException, ServletException, IOException {
        
        System.out.println("=== LIST CURRICULUMS METHOD STARTED ===");
        
        List<Curriculum> curriculums = curriculumDAO.getAllCurriculums();
        
        System.out.println("DEBUG: Retrieved " + curriculums.size() + " curriculums from DAO");
        for (Curriculum c : curriculums) {
            System.out.println("Curriculum: ID=" + c.getId() + ", Name=" + c.getNameCurriculum());
        }
        
        request.setAttribute("curriculums", curriculums);
        RequestDispatcher dispatcher = request.getRequestDispatcher("/jsp/curriculum/list.jsp");
        dispatcher.forward(request, response);
        
        System.out.println("=== LIST CURRICULUMS METHOD FINISHED ===");
    }

    private void showNewForm(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        RequestDispatcher dispatcher = request.getRequestDispatcher("/jsp/curriculum/addc.jsp");
        dispatcher.forward(request, response);
    }

    private void showEditForm(HttpServletRequest request, HttpServletResponse response) 
            throws SQLException, ServletException, IOException {
        
        System.out.println("=== SHOW EDIT FORM STARTED ===");
        int id = Integer.parseInt(request.getParameter("id"));
        System.out.println("Editing curriculum ID: " + id);
        
        Curriculum curriculum = curriculumDAO.getCurriculum(id);
        System.out.println("Retrieved curriculum: " + (curriculum != null ? curriculum.getNameCurriculum() : "NULL"));
        
        request.setAttribute("curriculum", curriculum);
        RequestDispatcher dispatcher = request.getRequestDispatcher("/jsp/curriculum/edit.jsp");
        dispatcher.forward(request, response);
        
        System.out.println("=== SHOW EDIT FORM FINISHED ===");
    }

    private void updateCurriculum(HttpServletRequest request, HttpServletResponse response) 
            throws SQLException, IOException, ServletException {
        
        System.out.println("=== UPDATE CURRICULUM STARTED ===");
        
        try {
            int id = Integer.parseInt(request.getParameter("id"));
            System.out.println("Updating curriculum ID: " + id);
            
            // ЛОГИРУЕМ ВСЕ ПАРАМЕТРЫ
            System.out.println("Update request parameters:");
            java.util.Enumeration<String> paramNames = request.getParameterNames();
            while (paramNames.hasMoreElements()) {
                String paramName = paramNames.nextElement();
                String paramValue = request.getParameter(paramName);
                System.out.println("  " + paramName + " = " + paramValue);
            }
            
            Curriculum curriculum = new Curriculum();
            curriculum.setId(id);
            curriculum.setAcademicYear(request.getParameter("AcademicYear"));
            curriculum.setSpeciality(request.getParameter("Speciality"));
            curriculum.setQualification(request.getParameter("Qualification"));
            curriculum.setFormEducation(request.getParameter("FormEducation"));
            curriculum.setNameCurriculum(request.getParameter("NameCurriculum"));
            curriculum.setCourse(request.getParameter("Course"));
            
            System.out.println("Curriculum object for update:");
            System.out.println("  ID: " + curriculum.getId());
            System.out.println("  AcademicYear: " + curriculum.getAcademicYear());
            System.out.println("  Speciality: " + curriculum.getSpeciality());
            System.out.println("  NameCurriculum: " + curriculum.getNameCurriculum());
            
            System.out.println("Calling curriculumDAO.updateCurriculum...");
            boolean updated = curriculumDAO.updateCurriculum(curriculum);
            System.out.println("Update result: " + updated);
            
            response.sendRedirect("list");
            
        } catch (Exception e) {
            System.out.println("ERROR in updateCurriculum: " + e.getMessage());
            e.printStackTrace();
            request.setAttribute("error", "Ошибка при обновлении: " + e.getMessage());
            RequestDispatcher dispatcher = request.getRequestDispatcher("/jsp/curriculum/edit.jsp");
            dispatcher.forward(request, response);
        }
    }
    private void insertCurriculum(HttpServletRequest request, HttpServletResponse response) 
            throws SQLException, IOException, ServletException {
        
        System.out.println("=== INSERT CURRICULUM STARTED ===");
        
        try {
            Curriculum curriculum = new Curriculum();
            
            // ЛОГИРУЕМ ВСЕ ПАРАМЕТРЫ
            System.out.println("Request parameters:");
            java.util.Enumeration<String> paramNames = request.getParameterNames();
            while (paramNames.hasMoreElements()) {
                String paramName = paramNames.nextElement();
                String paramValue = request.getParameter(paramName);
                System.out.println("  " + paramName + " = " + paramValue);
            }
            
            // Заполняем объект
            curriculum.setAcademicYear(request.getParameter("AcademicYear"));
            curriculum.setSpeciality(request.getParameter("Speciality"));
            curriculum.setQualification(request.getParameter("Qualification"));
            curriculum.setFormEducation(request.getParameter("FormEducation"));
            curriculum.setNameCurriculum(request.getParameter("NameCurriculum"));
            curriculum.setCourse(request.getParameter("Course"));
            
            System.out.println("Curriculum object created:");
            System.out.println("  AcademicYear: " + curriculum.getAcademicYear());
            System.out.println("  Speciality: " + curriculum.getSpeciality());
            System.out.println("  Qualification: " + curriculum.getQualification());
            System.out.println("  FormEducation: " + curriculum.getFormEducation());
            System.out.println("  NameCurriculum: " + curriculum.getNameCurriculum());
            System.out.println("  Course: " + curriculum.getCourse());
            
            // Вызываем DAO
            System.out.println("Calling curriculumDAO.addCurriculum...");
            curriculumDAO.addCurriculum(curriculum);
            System.out.println("DAO call completed");
            
            System.out.println("Redirecting to list...");
            response.sendRedirect("list");
            
        } catch (Exception e) {
            System.out.println("ERROR in insertCurriculum: " + e.getMessage());
            e.printStackTrace();
            request.setAttribute("error", "Ошибка: " + e.getMessage());
            RequestDispatcher dispatcher = request.getRequestDispatcher("/jsp/curriculum/add.jsp");
            dispatcher.forward(request, response);
        }
    }

    

    private void deleteCurriculum(HttpServletRequest request, HttpServletResponse response) 
            throws SQLException, IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        curriculumDAO.deleteCurriculum(id);
        response.sendRedirect("list");
    }
}