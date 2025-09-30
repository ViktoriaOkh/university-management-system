package controller;

import dao.FacultyDAO;
import model.Faculty;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

@WebServlet("/faculty/*")
public class FacultyController extends HttpServlet {
    private FacultyDAO facultyDAO;

    public void init() {
        facultyDAO = new FacultyDAO();
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        doGet(request, response);
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String action = request.getPathInfo();
        System.out.println("Faculty action: " + action);

        try {
            if (action == null) {
                listFaculties(request, response);
                return;
            }

            switch (action) {
                case "/new":
                    showNewForm(request, response);
                    break;
                case "/insert":
                    insertFaculty(request, response);
                    break;
                case "/delete":
                    deleteFaculty(request, response);
                    break;
                case "/edit":
                    showEditForm(request, response);
                    break;
                case "/update":
                    updateFaculty(request, response);
                    break;
                case "/list":
                    listFaculties(request, response);
                    break;
                default:
                    listFaculties(request, response);
                    break;
            }
        } catch (SQLException ex) {
            throw new ServletException(ex);
        }
    }

    private void listFaculties(HttpServletRequest request, HttpServletResponse response) 
            throws SQLException, ServletException, IOException {
        List<Faculty> faculties = facultyDAO.getAllFaculties();
        request.setAttribute("faculties", faculties);
        RequestDispatcher dispatcher = request.getRequestDispatcher("/jsp/faculty/listf.jsp");
        dispatcher.forward(request, response);
    }

    private void showNewForm(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        RequestDispatcher dispatcher = request.getRequestDispatcher("/jsp/faculty/addf.jsp");
        dispatcher.forward(request, response);
    }

    private void showEditForm(HttpServletRequest request, HttpServletResponse response) 
            throws SQLException, ServletException, IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        Faculty faculty = facultyDAO.getFaculty(id);
        RequestDispatcher dispatcher = request.getRequestDispatcher("/jsp/faculty/editf.jsp");
        request.setAttribute("faculty", faculty);
        dispatcher.forward(request, response);
    }

    private void insertFaculty(HttpServletRequest request, HttpServletResponse response) 
            throws SQLException, IOException, ServletException {
        
        System.out.println("=== INSERT FACULTY STARTED ===");
        
        try {
            // Логируем все параметры запроса
            System.out.println("Request parameters received:");
            java.util.Enumeration<String> paramNames = request.getParameterNames();
            while (paramNames.hasMoreElements()) {
                String paramName = paramNames.nextElement();
                String paramValue = request.getParameter(paramName);
                System.out.println("  " + paramName + " = " + paramValue);
            }
            
            Faculty faculty = new Faculty();
            
            // Получаем параметры с проверкой
            String nameFaculty = request.getParameter("NameFaculty");
            String shortNameFaculty = request.getParameter("ShortNameFaculty");
            
            System.out.println("NameFaculty parameter: " + nameFaculty);
            System.out.println("ShortNameFaculty parameter: " + shortNameFaculty);
            
            if (nameFaculty == null || nameFaculty.trim().isEmpty()) {
                throw new Exception("Название факультета не может быть пустым");
            }
            
            faculty.setNameFaculty(nameFaculty);
            faculty.setShortNameFaculty(shortNameFaculty != null ? shortNameFaculty : "");
            
            System.out.println("Faculty object created:");
            System.out.println("  NameFaculty: " + faculty.getNameFaculty());
            System.out.println("  ShortNameFaculty: " + faculty.getShortNameFaculty());
            
            System.out.println("Calling facultyDAO.addFaculty...");
            facultyDAO.addFaculty(faculty);
            System.out.println("DAO call completed successfully");
            
            System.out.println("Redirecting to /faculty/list");
            response.sendRedirect("list");
            
        } catch (Exception e) {
            System.out.println("ERROR in insertFaculty: " + e.getMessage());
            e.printStackTrace();
            request.setAttribute("error", "Ошибка при добавлении: " + e.getMessage());
            RequestDispatcher dispatcher = request.getRequestDispatcher("/jsp/faculty/addf.jsp");
            dispatcher.forward(request, response);
        }
    }

    private void updateFaculty(HttpServletRequest request, HttpServletResponse response) 
            throws SQLException, IOException, ServletException {
        try {
            int id = Integer.parseInt(request.getParameter("id"));
            Faculty faculty = new Faculty();
            
            faculty.setId(id);
            // ИСПРАВЛЕНО: используем правильные имена методов
            faculty.setNameFaculty(request.getParameter("NameFaculty"));
            faculty.setShortNameFaculty(request.getParameter("ShortNameFaculty"));
            
            facultyDAO.updateFaculty(faculty);
            response.sendRedirect("list");
            
        } catch (Exception e) {
            System.out.println("ERROR updating faculty: " + e.getMessage());
            e.printStackTrace();
            request.setAttribute("error", "Ошибка при обновлении: " + e.getMessage());
            RequestDispatcher dispatcher = request.getRequestDispatcher("/jsp/faculty/editf.jsp");
            dispatcher.forward(request, response);
        }
    }

    private void deleteFaculty(HttpServletRequest request, HttpServletResponse response) 
            throws SQLException, IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        facultyDAO.deleteFaculty(id);
        response.sendRedirect("list");
    }
}