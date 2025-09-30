package dao;

import model.Chair;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ChairDAO {
    private static final String INSERT_CHAIR = "INSERT INTO \"Chair\" (\"IdFaculty\", \"NameChair\", \"ShortNameChair\") VALUES (?, ?, ?)";
    private static final String SELECT_CHAIR_BY_ID = "SELECT * FROM \"Chair\" WHERE \"ID\" = ?";
    private static final String SELECT_ALL_CHAIRS = "SELECT * FROM \"Chair\" ORDER BY \"NameChair\"";
    private static final String DELETE_CHAIR = "DELETE FROM \"Chair\" WHERE \"ID\" = ?";
    private static final String UPDATE_CHAIR = "UPDATE \"Chair\" SET \"IdFaculty\" = ?, \"NameChair\" = ?, \"ShortNameChair\" = ? WHERE \"ID\" = ?";

    public void addChair(Chair chair) throws SQLException {
        Connection conn = DatabaseUtil.getConnection();
        try (PreparedStatement stmt = conn.prepareStatement(INSERT_CHAIR, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setInt(1, chair.getIdFaculty());
            stmt.setString(2, chair.getNameChair());
            stmt.setString(3, chair.getShortNameChair());
            stmt.executeUpdate();
            
            try (ResultSet generatedKeys = stmt.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    chair.setId(generatedKeys.getInt(1));
                }
            }
        } finally {
            DatabaseUtil.closeConnection(conn);
        }
    }

    public Chair getChair(int id) throws SQLException {
        Chair chair = null;
        Connection conn = DatabaseUtil.getConnection();
        try (PreparedStatement stmt = conn.prepareStatement(SELECT_CHAIR_BY_ID)) {
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                chair = new Chair();
                chair.setId(rs.getInt("ID"));
                chair.setIdFaculty(rs.getInt("IdFaculty"));
                chair.setNameChair(rs.getString("NameChair"));
                chair.setShortNameChair(rs.getString("ShortNameChair"));
            }
        } finally {
            DatabaseUtil.closeConnection(conn);
        }
        return chair;
    }

    public List<Chair> getAllChairs() throws SQLException {
        List<Chair> chairs = new ArrayList<>();
        Connection conn = DatabaseUtil.getConnection();
        try (PreparedStatement stmt = conn.prepareStatement(SELECT_ALL_CHAIRS);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                Chair chair = new Chair();
                chair.setId(rs.getInt("ID"));
                chair.setIdFaculty(rs.getInt("IdFaculty"));
                chair.setNameChair(rs.getString("NameChair"));
                chair.setShortNameChair(rs.getString("ShortNameChair"));
                chairs.add(chair);
            }
        } finally {
            DatabaseUtil.closeConnection(conn);
        }
        return chairs;
    }

    public boolean updateChair(Chair chair) throws SQLException {
        boolean rowUpdated;
        Connection conn = DatabaseUtil.getConnection();
        try (PreparedStatement stmt = conn.prepareStatement(UPDATE_CHAIR)) {
            stmt.setInt(1, chair.getIdFaculty());
            stmt.setString(2, chair.getNameChair());
            stmt.setString(3, chair.getShortNameChair());
            stmt.setInt(4, chair.getId());
            rowUpdated = stmt.executeUpdate() > 0;
        } finally {
            DatabaseUtil.closeConnection(conn);
        }
        return rowUpdated;
    }

    public boolean deleteChair(int id) throws SQLException {
        boolean rowDeleted;
        Connection conn = DatabaseUtil.getConnection();
        try (PreparedStatement stmt = conn.prepareStatement(DELETE_CHAIR)) {
            stmt.setInt(1, id);
            rowDeleted = stmt.executeUpdate() > 0;
        } finally {
            DatabaseUtil.closeConnection(conn);
        }
        return rowDeleted;
    }
}
