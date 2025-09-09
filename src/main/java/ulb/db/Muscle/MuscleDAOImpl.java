package ulb.db.Muscle;

import java.sql.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import ulb.models.Muscle.Muscle;

public class MuscleDAOImpl implements MuscleDAO {

    @Override
    public String getQuery() {
        return "SELECT ID, NAME FROM MUSCLE WHERE ID = ?;";
    }

    @Override
    public String deleteQuery() {
        return "DELETE FROM MUSCLE WHERE ID = ?;";
    }

    public Muscle get(String name) throws SQLException {
        Connection conn = db.getConnection();
        Muscle muscle = null;
        String QUERY = "SELECT ID, NAME FROM MUSCLE WHERE NAME = ?;";
        PreparedStatement ps = conn.prepareStatement(QUERY);
        ps.setString(1, name);
        ResultSet result = ps.executeQuery();
        if (result.next()) {
            muscle = resultTo(result);
        }
        ps.close();
        return muscle;
    }

    @Override
    public Muscle resultTo(ResultSet res) throws SQLException {
        int id = res.getInt("id");
        String name = res.getString("name");
        return new Muscle(id, name);
    }

    public List<String> getAllMusclesNames() throws SQLException {
        Connection conn = db.getConnection();
        List<String> muscles = new ArrayList<>();
        String QUERY = "SELECT MUSCLE.NAME FROM MUSCLE;";
        PreparedStatement ps = conn.prepareStatement(QUERY);
        ResultSet res = ps.executeQuery();
        while (res.next()) {
            muscles.add(res.getString("name"));
        }
        ps.close();
        return Collections.unmodifiableList(muscles);
    }

    @Override
    public List<Muscle> getAll() throws SQLException {
        Connection conn = db.getConnection();
        List<Muscle> muscles = new ArrayList<>();
        String QUERY = "SELECT ID, NAME FROM MUSCLE;";
        PreparedStatement ps = conn.prepareStatement(QUERY);
        ResultSet res = ps.executeQuery();
        while (res.next()) {
            muscles.add(resultTo(res));
        }
        ps.close();
        return Collections.unmodifiableList(muscles);
    }

    public int insert(Muscle muscle) throws SQLException {
        Connection conn = db.getConnection();
        String QUERY = "INSERT INTO MUSCLE (NAME) VALUES (?);";
        PreparedStatement ps = conn.prepareStatement(QUERY, Statement.RETURN_GENERATED_KEYS);
        ps.setString(1, muscle.getName());
        int result = ps.executeUpdate();
        ResultSet rs = ps.getGeneratedKeys();
        if (rs.next()) {
            muscle.setId(rs.getInt(1));
        }
        ps.close();
        return result;
    }

    public int update(Muscle muscle) throws SQLException {
        Connection conn = db.getConnection();
        String QUERY = "UPDATE MUSCLE SET NAME = ? WHERE ID = ?;";
        PreparedStatement ps = conn.prepareStatement(QUERY);
        ps.setString(1, muscle.getName());
        ps.setInt(2, muscle.getId());
        int result = ps.executeUpdate();
        ps.close();
        return result;
    }
}
