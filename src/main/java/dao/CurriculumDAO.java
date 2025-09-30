package dao;

import model.Curriculum;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CurriculumDAO {
    private static final String INSERT_CURRICULUM = "INSERT INTO Curriculum (academic_year, speciality, qualification, form_education, name_curriculum, course) VALUES (?, ?, ?, ?, ?, ?)";
    private static final String SELECT_CURRICULUM_BY_ID = "SELECT * FROM Curriculum WHERE id = ?";
    private static final String SELECT_ALL_CURRICULUMS = "SELECT * FROM Curriculum ORDER BY academic_year DESC";
    private static final String DELETE_CURRICULUM = "DELETE FROM Curriculum WHERE id = ?";
    private static final String UPDATE_CURRICULUM = "UPDATE Curriculum SET academic_year = ?, speciality = ?, qualification = ?, form_education = ?, name_curriculum = ?, course = ? WHERE id = ?";

    public List<Curriculum> getAllCurriculums() throws SQLException {
        System.out.println("=== GET ALL CURRICULUMS DAO METHOD ===");
        
        List<Curriculum> curriculums = new ArrayList<>();
        Connection conn = DatabaseUtil.getConnection();
        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(SELECT_ALL_CURRICULUMS)) {
            
            System.out.println("Executing query: " + SELECT_ALL_CURRICULUMS);
            
            while (rs.next()) {
                Curriculum curriculum = new Curriculum();
                curriculum.setId(rs.getInt("id"));
                curriculum.setAcademicYear(rs.getString("academic_year"));
                curriculum.setSpeciality(rs.getString("speciality"));
                curriculum.setQualification(rs.getString("qualification"));
                curriculum.setFormEducation(rs.getString("form_education"));
                curriculum.setNameCurriculum(rs.getString("name_curriculum"));
                curriculum.setCourse(rs.getString("course"));
                
                System.out.println("Loaded curriculum: " + curriculum.getId() + " - " + curriculum.getNameCurriculum());
                curriculums.add(curriculum);
            }
            
            System.out.println("Total loaded: " + curriculums.size());
            
        } finally {
            DatabaseUtil.closeConnection(conn);
        }
        return curriculums;
    }

    // Вспомогательный метод для проверки наличия столбца
    private boolean hasColumn(ResultSet rs, String columnName) {
        try {
            rs.findColumn(columnName);
            return true;
        } catch (SQLException e) {
            return false;
        }
    }

    // Остальные методы остаются без изменений
    public void addCurriculum(Curriculum curriculum) throws SQLException {
        Connection conn = null;
        PreparedStatement stmt = null;
        
        System.out.println("=== ADD CURRICULUM DAO STARTED ===");
        
        try {
            // Получаем соединение
            conn = DatabaseUtil.getConnection();
            System.out.println("Database connection obtained: " + (conn != null));
            System.out.println("Connection is closed: " + conn.isClosed());
            System.out.println("Connection auto-commit: " + conn.getAutoCommit());
            
            // Подготавливаем statement
            stmt = conn.prepareStatement(INSERT_CURRICULUM, Statement.RETURN_GENERATED_KEYS);
            System.out.println("PreparedStatement created");
            
            // Устанавливаем параметры
            stmt.setString(1, curriculum.getAcademicYear());
            stmt.setString(2, curriculum.getSpeciality());
            stmt.setString(3, curriculum.getQualification());
            stmt.setString(4, curriculum.getFormEducation());
            stmt.setString(5, curriculum.getNameCurriculum());
            stmt.setString(6, curriculum.getCourse());
            
            System.out.println("Parameters set, executing update...");
            System.out.println("SQL: " + INSERT_CURRICULUM);
            
            // Выполняем запрос
            int rowsAffected = stmt.executeUpdate();
            System.out.println("ExecuteUpdate completed, rows affected: " + rowsAffected);
            
            if (rowsAffected > 0) {
                // Получаем сгенерированный ID
                ResultSet generatedKeys = stmt.getGeneratedKeys();
                if (generatedKeys.next()) {
                    int newId = generatedKeys.getInt(1);
                    curriculum.setId(newId);
                    System.out.println("Generated ID: " + newId);
                } else {
                    System.out.println("No generated keys returned");
                }
                generatedKeys.close();
            } else {
                System.out.println("NO ROWS AFFECTED - INSERT FAILED!");
            }
            
            // Сразу проверяем в БД
            System.out.println("Checking current data in table...");
            Statement checkStmt = conn.createStatement();
            ResultSet rs = checkStmt.executeQuery("SELECT COUNT(*) as count, MAX(id) as max_id FROM curriculum");
            if (rs.next()) {
                System.out.println("Current table state - Count: " + rs.getInt("count") + ", Max ID: " + rs.getInt("max_id"));
            }
            checkStmt.close();
            
        } catch (SQLException e) {
            System.out.println("SQLException in addCurriculum: " + e.getMessage());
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
        
        System.out.println("=== ADD CURRICULUM DAO FINISHED ===");
    }
    public Curriculum getCurriculum(int id) throws SQLException {
        Curriculum curriculum = null;
        Connection conn = DatabaseUtil.getConnection();
        try (PreparedStatement stmt = conn.prepareStatement(SELECT_CURRICULUM_BY_ID)) {
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                curriculum = new Curriculum();
                curriculum.setId(rs.getInt("id"));
                curriculum.setAcademicYear(rs.getString("academic_year"));
                curriculum.setSpeciality(rs.getString("speciality"));
                curriculum.setQualification(rs.getString("qualification"));
                curriculum.setFormEducation(rs.getString("form_education"));
                curriculum.setNameCurriculum(rs.getString("name_curriculum"));
                curriculum.setCourse(rs.getString("course"));
            }
        } finally {
            DatabaseUtil.closeConnection(conn);
        }
        return curriculum;
    }

    public boolean updateCurriculum(Curriculum curriculum) throws SQLException {
        Connection conn = null;
        PreparedStatement stmt = null;
        
        System.out.println("=== UPDATE CURRICULUM DAO STARTED ===");
        System.out.println("Updating curriculum ID: " + curriculum.getId());
        
        try {
            conn = DatabaseUtil.getConnection();
            stmt = conn.prepareStatement(UPDATE_CURRICULUM);
            
            // Устанавливаем параметры
            stmt.setString(1, curriculum.getAcademicYear());
            stmt.setString(2, curriculum.getSpeciality());
            stmt.setString(3, curriculum.getQualification());
            stmt.setString(4, curriculum.getFormEducation());
            stmt.setString(5, curriculum.getNameCurriculum());
            stmt.setString(6, curriculum.getCourse());
            stmt.setInt(7, curriculum.getId());
            
            System.out.println("Update SQL: " + UPDATE_CURRICULUM);
            System.out.println("With values: " + curriculum.getAcademicYear() + ", " + 
                             curriculum.getSpeciality() + ", " + curriculum.getNameCurriculum() + ", ID: " + curriculum.getId());
            
            int rowsAffected = stmt.executeUpdate();
            System.out.println("Update completed, rows affected: " + rowsAffected);
            
            return rowsAffected > 0;
            
        } catch (SQLException e) {
            System.out.println("SQLException in updateCurriculum: " + e.getMessage());
            System.out.println("SQL State: " + e.getSQLState());
            System.out.println("Error Code: " + e.getErrorCode());
            e.printStackTrace();
            throw e;
        } finally {
            if (stmt != null) stmt.close();
            if (conn != null) conn.close();
        }
    }
    public boolean deleteCurriculum(int id) throws SQLException {
        boolean rowDeleted;
        Connection conn = DatabaseUtil.getConnection();
        try (PreparedStatement stmt = conn.prepareStatement(DELETE_CURRICULUM)) {
            stmt.setInt(1, id);
            rowDeleted = stmt.executeUpdate() > 0;
        } finally {
            DatabaseUtil.closeConnection(conn);
        }
        return rowDeleted;
    }
}