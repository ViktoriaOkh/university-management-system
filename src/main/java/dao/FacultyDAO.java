package dao;

import model.Faculty;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class FacultyDAO {
    // Исправленные SQL-запросы согласно реальной структуре таблицы
    private static final String INSERT_FACULTY = "INSERT INTO Faculty (namefaculty, shortnamefaculty) VALUES (?, ?)";
    private static final String SELECT_FACULTY_BY_ID = "SELECT * FROM Faculty WHERE id = ?";
    private static final String SELECT_ALL_FACULTIES = "SELECT * FROM Faculty ORDER BY namefaculty";
    private static final String DELETE_FACULTY = "DELETE FROM Faculty WHERE id = ?";
    private static final String UPDATE_FACULTY = "UPDATE Faculty SET namefaculty = ?, shortnamefaculty = ? WHERE id = ?";

    public void addFaculty(Faculty faculty) throws SQLException {
        Connection conn = null;
        PreparedStatement stmt = null;
        
        System.out.println("=== FACULTY DAO - ADD FACULTY ===");
        System.out.println("Faculty to save: " + faculty.getNameFaculty() + ", " + faculty.getShortNameFaculty());
        
        try {
            conn = DatabaseUtil.getConnection();
            System.out.println("Database connection established: " + (conn != null));
            System.out.println("Connection is closed: " + conn.isClosed());
            
            stmt = conn.prepareStatement(INSERT_FACULTY, Statement.RETURN_GENERATED_KEYS);
            System.out.println("PreparedStatement created");
            
            stmt.setString(1, faculty.getNameFaculty());
            stmt.setString(2, faculty.getShortNameFaculty());
            
            System.out.println("Executing SQL: " + INSERT_FACULTY);
            System.out.println("With values: '" + faculty.getNameFaculty() + "', '" + faculty.getShortNameFaculty() + "'");
            
            int rowsAffected = stmt.executeUpdate();
            System.out.println("Rows affected: " + rowsAffected);
            
            if (rowsAffected > 0) {
                ResultSet generatedKeys = stmt.getGeneratedKeys();
                if (generatedKeys.next()) {
                    int newId = generatedKeys.getInt(1);
                    faculty.setId(newId);
                    System.out.println("Generated ID: " + newId);
                } else {
                    System.out.println("No generated ID returned");
                }
                generatedKeys.close();
            }
            
            // Проверим сразу что записалось в БД
            Statement checkStmt = conn.createStatement();
            ResultSet rs = checkStmt.executeQuery("SELECT COUNT(*) as count FROM faculty");
            if (rs.next()) {
                System.out.println("Total records in faculty table: " + rs.getInt("count"));
            }
            checkStmt.close();
            
        } catch (SQLException e) {
            System.out.println("SQL ERROR in addFaculty: " + e.getMessage());
            System.out.println("SQL State: " + e.getSQLState());
            System.out.println("Error Code: " + e.getErrorCode());
            e.printStackTrace();
            throw e;
        } finally {
            if (stmt != null) {
                stmt.close();
                System.out.println("Statement closed");
            }
            if (conn != null) {
                conn.close();
                System.out.println("Connection closed");
            }
        }
    }

    public Faculty getFaculty(int id) throws SQLException {
        Faculty faculty = null;
        Connection conn = DatabaseUtil.getConnection();
        try (PreparedStatement stmt = conn.prepareStatement(SELECT_FACULTY_BY_ID)) {
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                faculty = new Faculty();
                faculty.setId(rs.getInt("id"));
                faculty.setNameFaculty(rs.getString("namefaculty"));           // Исправлено
                faculty.setShortNameFaculty(rs.getString("shortnamefaculty")); // Исправлено
            }
        } finally {
            DatabaseUtil.closeConnection(conn);
        }
        return faculty;
    }

    public List<Faculty> getAllFaculties() throws SQLException {
        List<Faculty> faculties = new ArrayList<>();
        Connection conn = DatabaseUtil.getConnection();
        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(SELECT_ALL_FACULTIES)) {
            while (rs.next()) {
                Faculty faculty = new Faculty();
                faculty.setId(rs.getInt("id"));
                faculty.setNameFaculty(rs.getString("namefaculty"));           // Исправлено
                faculty.setShortNameFaculty(rs.getString("shortnamefaculty")); // Исправлено
                faculties.add(faculty);
            }
        } finally {
            DatabaseUtil.closeConnection(conn);
        }
        return faculties;
    }

    public boolean updateFaculty(Faculty faculty) throws SQLException {
        boolean rowUpdated;
        Connection conn = DatabaseUtil.getConnection();
        try (PreparedStatement stmt = conn.prepareStatement(UPDATE_FACULTY)) {
            stmt.setString(1, faculty.getNameFaculty());
            stmt.setString(2, faculty.getShortNameFaculty());
            stmt.setInt(3, faculty.getId());
            
            rowUpdated = stmt.executeUpdate() > 0;
        } finally {
            DatabaseUtil.closeConnection(conn);
        }
        return rowUpdated;
    }

    public boolean deleteFaculty(int id) throws SQLException {
        boolean rowDeleted;
        Connection conn = DatabaseUtil.getConnection();
        try (PreparedStatement stmt = conn.prepareStatement(DELETE_FACULTY)) {
            stmt.setInt(1, id);
            rowDeleted = stmt.executeUpdate() > 0;
        } finally {
            DatabaseUtil.closeConnection(conn);
        }
        return rowDeleted;
    }
}