package controller;

import dao.ChairDAO;
import dao.FacultyDAO;
import model.Chair;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

@WebServlet(name = "ChairController", urlPatterns = {"/chair"})
public class ChairController extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private ChairDAO chairDAO;
    private FacultyDAO facultyDAO;

    @Override
    public void init() {
        chairDAO = new ChairDAO();
        facultyDAO = new FacultyDAO();
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        doGet(request, response);
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        String action = request.getParameter("action");
        
        System.out.println("=== CHAIR CONTROLLER ===");
        System.out.println("Action: " + action);
        System.out.println("Context Path: " + request.getContextPath());
        System.out.println("Request URI: " + request.getRequestURI());
        
        try {
            if (action == null) {
                listChairs(request, response);
                return;
            }
            
            switch (action) {
                case "new":
                    showNewForm(request, response);
                    break;
                case "insert":
                    insertChair(request, response);
                    break;
                case "delete":
                    deleteChair(request, response);
                    break;
                case "edit":
                    showEditForm(request, response);
                    break;
                case "update":
                    updateChair(request, response);
                    break;
                case "list":
                    listChairs(request, response);
                    break;
                default:
                    listChairs(request, response);
                    break;
            }
        } catch (SQLException ex) {
            throw new ServletException(ex);
        }
    }

    private void listChairs(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, ServletException, IOException {
        System.out.println("Listing chairs...");
        List<Chair> chairs = chairDAO.getAllChairs();
        System.out.println("Found " + chairs.size() + " chairs");
        request.setAttribute("chairs", chairs);
        RequestDispatcher dispatcher = request.getRequestDispatcher("/jsp/chair/listc.jsp");
        dispatcher.forward(request, response);
    }

    private void showNewForm(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException, SQLException {
        System.out.println("Showing new form...");
        request.setAttribute("faculties", facultyDAO.getAllFaculties());
        RequestDispatcher dispatcher = request.getRequestDispatcher("/jsp/chair/addc.jsp");
        dispatcher.forward(request, response);
    }

    private void showEditForm(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, ServletException, IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        System.out.println("Editing chair ID: " + id);
        
        Chair existingChair = chairDAO.getChair(id);
        if (existingChair == null) {
            System.out.println("Chair not found with ID: " + id);
            response.sendError(HttpServletResponse.SC_NOT_FOUND);
            return;
        }
        
        request.setAttribute("chair", existingChair);
        request.setAttribute("faculties", facultyDAO.getAllFaculties());
        RequestDispatcher dispatcher = request.getRequestDispatcher("/jsp/chair/editc.jsp");
        dispatcher.forward(request, response);
    }

    private void insertChair(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, IOException {
        System.out.println("Inserting chair...");
        int IdFaculty = Integer.parseInt(request.getParameter("IdFaculty"));
        String NameChair = request.getParameter("NameChair");
        String ShortNameChair = request.getParameter("ShortNameChair");
        
        System.out.println("Params: IdFaculty=" + IdFaculty + ", NameChair=" + NameChair + ", ShortNameChair=" + ShortNameChair);
        
        Chair newChair = new Chair();
        newChair.setIdFaculty(IdFaculty);
        newChair.setNameChair(NameChair);
        newChair.setShortNameChair(ShortNameChair);
        
        chairDAO.addChair(newChair);
        response.sendRedirect(request.getContextPath() + "/chair?action=list");
    }

    private void updateChair(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, IOException {
        System.out.println("Updating chair...");
        int id = Integer.parseInt(request.getParameter("id"));
        int IdFaculty = Integer.parseInt(request.getParameter("IdFaculty"));
        String NameChair = request.getParameter("NameChair");
        String ShortNameChair = request.getParameter("ShortNameChair");
        
        System.out.println("Update params: id=" + id + ", IdFaculty=" + IdFaculty + ", NameChair=" + NameChair);
        
        Chair chair = new Chair();
        chair.setId(id);
        chair.setIdFaculty(IdFaculty);
        chair.setNameChair(NameChair);
        chair.setShortNameChair(ShortNameChair);
        
        boolean updated = chairDAO.updateChair(chair);
        System.out.println("Update result: " + updated);
        
        response.sendRedirect(request.getContextPath() + "/chair?action=list");
    }

    private void deleteChair(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        System.out.println("Deleting chair ID: " + id);
        
        boolean deleted = chairDAO.deleteChair(id);
        System.out.println("Delete result: " + deleted);
        
        response.sendRedirect(request.getContextPath() + "/chair?action=list");
    }
}