package controller;

import dao.DisciplineDAO;
import dao.CurriculumDAO;
import dao.ChairDAO;
import model.Discipline;
import model.Curriculum;
import model.Chair;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

@WebServlet("/discipline/*")
public class DisciplineController extends HttpServlet {
    private DisciplineDAO disciplineDAO;
    private CurriculumDAO curriculumDAO;
    private ChairDAO chairDAO;

    public void init() {
        disciplineDAO = new DisciplineDAO();
        curriculumDAO = new CurriculumDAO();
        chairDAO = new ChairDAO();
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        doGet(request, response);
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getPathInfo();

        try {
            if (action == null) {
                listDisciplines(request, response);
                return;
            }

            switch (action) {
                case "/new":
                    showNewForm(request, response);
                    break;
                case "/insert":
                    insertDiscipline(request, response);
                    break;
                case "/delete":
                    deleteDiscipline(request, response);
                    break;
                case "/edit":
                    showEditForm(request, response);
                    break;
                case "/update":
                    updateDiscipline(request, response);
                    break;
                case "/list":
                    listDisciplines(request, response);
                    break;
                default:
                    listDisciplines(request, response);
                    break;
            }
        } catch (SQLException ex) {
            throw new ServletException(ex);
        } catch (Exception ex) {
            throw new ServletException(ex);
        }
    }

    private void listDisciplines(HttpServletRequest request, HttpServletResponse response) throws SQLException, ServletException, IOException {
        List<Discipline> disciplines = disciplineDAO.getAllDisciplines();
        request.setAttribute("disciplines", disciplines);
        RequestDispatcher dispatcher = request.getRequestDispatcher("/jsp/discipline/listd.jsp");
        dispatcher.forward(request, response);
    }

    private void showNewForm(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException, SQLException {
        // Получаем списки для выпадающих меню
        List<Curriculum> curriculums = curriculumDAO.getAllCurriculums();
        List<Chair> chairs = chairDAO.getAllChairs();
        
        request.setAttribute("curriculums", curriculums);
        request.setAttribute("chairs", chairs);
        
        RequestDispatcher dispatcher = request.getRequestDispatcher("/jsp/discipline/addd.jsp");
        dispatcher.forward(request, response);
    }

    private void showEditForm(HttpServletRequest request, HttpServletResponse response) throws SQLException, ServletException, IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        Discipline discipline = disciplineDAO.getDiscipline(id);
        
        // Получаем списки для выпадающих меню
        List<Curriculum> curriculums = curriculumDAO.getAllCurriculums();
        List<Chair> chairs = chairDAO.getAllChairs();
        
        request.setAttribute("discipline", discipline);
        request.setAttribute("curriculums", curriculums);
        request.setAttribute("chairs", chairs);
        
        RequestDispatcher dispatcher = request.getRequestDispatcher("/jsp/discipline/editd.jsp");
        dispatcher.forward(request, response);
    }

    private void insertDiscipline(HttpServletRequest request, HttpServletResponse response) throws SQLException, IOException {
        try {
            Discipline discipline = new Discipline();
            
            // Обрабатываем параметры формы
            discipline.setIdCurriculum(Integer.parseInt(request.getParameter("IdCurriculum")));
            discipline.setIdChair(Integer.parseInt(request.getParameter("IdChair")));
            discipline.setNameDiscipline(request.getParameter("NameDiscipline"));
            discipline.setCourse(request.getParameter("Course"));
            discipline.setSemester(request.getParameter("Semester"));
            discipline.setLecture(request.getParameter("Lecture"));
            discipline.setLaboratory(request.getParameter("Laboratory"));
            discipline.setPractical(request.getParameter("Practical"));
            discipline.setExamen(request.getParameter("Examen"));
            discipline.setSetOff(request.getParameter("SetOff"));
            
            disciplineDAO.addDiscipline(discipline);
            response.sendRedirect("list");
            
        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("new?error=" + e.getMessage());
        }
    }

    private void updateDiscipline(HttpServletRequest request, HttpServletResponse response) throws SQLException, IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        Discipline discipline = new Discipline();
        
        discipline.setId(id);
        discipline.setIdCurriculum(Integer.parseInt(request.getParameter("IdCurriculum")));
        discipline.setIdChair(Integer.parseInt(request.getParameter("IdChair")));
        discipline.setNameDiscipline(request.getParameter("NameDiscipline"));
        discipline.setCourse(request.getParameter("Course"));
        discipline.setSemester(request.getParameter("Semester"));
        discipline.setLecture(request.getParameter("Lecture"));
        discipline.setLaboratory(request.getParameter("Laboratory"));
        discipline.setPractical(request.getParameter("Practical"));
        discipline.setExamen(request.getParameter("Examen"));
        discipline.setSetOff(request.getParameter("SetOff"));
        
        disciplineDAO.updateDiscipline(discipline);
        response.sendRedirect("list");
    }

    
    private void deleteDiscipline(HttpServletRequest request, HttpServletResponse response) throws SQLException, IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        disciplineDAO.deleteDiscipline(id);
        response.sendRedirect("list");
    }
}