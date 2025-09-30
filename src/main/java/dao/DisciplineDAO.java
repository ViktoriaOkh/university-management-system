package dao;

import model.Discipline;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DisciplineDAO {
    // Исправленные SQL-запросы согласно структуре модели Discipline
    private static final String INSERT_DISCIPLINE = "INSERT INTO Discipline (IdCurriculum, IdChair, NameDiscipline, Course, Semester, Lecture, Laboratory, Practical, Examen, SetOff) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
    private static final String SELECT_DISCIPLINE_BY_ID = "SELECT * FROM Discipline WHERE id = ?";
    private static final String SELECT_ALL_DISCIPLINES = "SELECT * FROM Discipline ORDER BY NameDiscipline";
    private static final String DELETE_DISCIPLINE = "DELETE FROM Discipline WHERE id = ?";
    private static final String UPDATE_DISCIPLINE = "UPDATE Discipline SET IdCurriculum = ?, IdChair = ?, NameDiscipline = ?, Course = ?, Semester = ?, Lecture = ?, Laboratory = ?, Practical = ?, Examen = ?, SetOff = ? WHERE id = ?";
    private static final String SELECT_DISCIPLINES_BY_CURRICULUM = "SELECT * FROM Discipline WHERE IdCurriculum = ?";

    public void addDiscipline(Discipline discipline) throws SQLException {
        Connection conn = DatabaseUtil.getConnection();
        try (PreparedStatement stmt = conn.prepareStatement(INSERT_DISCIPLINE, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setInt(1, discipline.getIdCurriculum());
            stmt.setInt(2, discipline.getIdChair());
            stmt.setString(3, discipline.getNameDiscipline());
            stmt.setString(4, discipline.getCourse());
            stmt.setString(5, discipline.getSemester());
            stmt.setString(6, discipline.getLecture());
            stmt.setString(7, discipline.getLaboratory());
            stmt.setString(8, discipline.getPractical());
            stmt.setString(9, discipline.getExamen());
            stmt.setString(10, discipline.getSetOff());
            
            stmt.executeUpdate();
            
            try (ResultSet generatedKeys = stmt.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    discipline.setId(generatedKeys.getInt(1));
                }
            }
        } finally {
            DatabaseUtil.closeConnection(conn);
        }
    }

    // Остальные методы остаются такими же как у вас, они правильные
    public Discipline getDiscipline(int id) throws SQLException {
        Discipline discipline = null;
        Connection conn = DatabaseUtil.getConnection();
        try (PreparedStatement stmt = conn.prepareStatement(SELECT_DISCIPLINE_BY_ID)) {
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                discipline = new Discipline();
                discipline.setId(rs.getInt("id"));
                discipline.setIdCurriculum(rs.getInt("IdCurriculum"));
                discipline.setIdChair(rs.getInt("IdChair"));
                discipline.setNameDiscipline(rs.getString("NameDiscipline"));
                discipline.setCourse(rs.getString("Course"));
                discipline.setSemester(rs.getString("Semester"));
                discipline.setLecture(rs.getString("Lecture"));
                discipline.setLaboratory(rs.getString("Laboratory"));
                discipline.setPractical(rs.getString("Practical"));
                discipline.setExamen(rs.getString("Examen"));
                discipline.setSetOff(rs.getString("SetOff"));
            }
        } finally {
            DatabaseUtil.closeConnection(conn);
        }
        return discipline;
    }

    public List<Discipline> getAllDisciplines() throws SQLException {
        List<Discipline> disciplines = new ArrayList<>();
        Connection conn = DatabaseUtil.getConnection();
        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(SELECT_ALL_DISCIPLINES)) {
            while (rs.next()) {
                Discipline discipline = new Discipline();
                discipline.setId(rs.getInt("id"));
                discipline.setIdCurriculum(rs.getInt("IdCurriculum"));
                discipline.setIdChair(rs.getInt("IdChair"));
                discipline.setNameDiscipline(rs.getString("NameDiscipline"));
                discipline.setCourse(rs.getString("Course"));
                discipline.setSemester(rs.getString("Semester"));
                discipline.setLecture(rs.getString("Lecture"));
                discipline.setLaboratory(rs.getString("Laboratory"));
                discipline.setPractical(rs.getString("Practical"));
                discipline.setExamen(rs.getString("Examen"));
                discipline.setSetOff(rs.getString("SetOff"));
                disciplines.add(discipline);
            }
        } finally {
            DatabaseUtil.closeConnection(conn);
        }
        return disciplines;
    }

    public boolean updateDiscipline(Discipline discipline) throws SQLException {
        boolean rowUpdated;
        Connection conn = DatabaseUtil.getConnection();
        try (PreparedStatement stmt = conn.prepareStatement(UPDATE_DISCIPLINE)) {
            stmt.setInt(1, discipline.getIdCurriculum());
            stmt.setInt(2, discipline.getIdChair());
            stmt.setString(3, discipline.getNameDiscipline());
            stmt.setString(4, discipline.getCourse());
            stmt.setString(5, discipline.getSemester());
            stmt.setString(6, discipline.getLecture());
            stmt.setString(7, discipline.getLaboratory());
            stmt.setString(8, discipline.getPractical());
            stmt.setString(9, discipline.getExamen());
            stmt.setString(10, discipline.getSetOff());
            stmt.setInt(11, discipline.getId());
            
            rowUpdated = stmt.executeUpdate() > 0;
        } finally {
            DatabaseUtil.closeConnection(conn);
        }
        return rowUpdated;
    }

    public boolean deleteDiscipline(int id) throws SQLException {
        boolean rowDeleted;
        Connection conn = DatabaseUtil.getConnection();
        try (PreparedStatement stmt = conn.prepareStatement(DELETE_DISCIPLINE)) {
            stmt.setInt(1, id);
            rowDeleted = stmt.executeUpdate() > 0;
        } finally {
            DatabaseUtil.closeConnection(conn);
        }
        return rowDeleted;
    }
}