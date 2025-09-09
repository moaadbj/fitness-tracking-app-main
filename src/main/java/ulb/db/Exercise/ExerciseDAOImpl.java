package ulb.db.Exercise;

import java.sql.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import ulb.models.Exercise.Exercise;
import ulb.models.Muscle.Muscle;

public class ExerciseDAOImpl implements ExerciseDAO {

    @Override
    public String getQuery() {
        return "SELECT ID, NAME, DESCRIPTION, IMAGE, DIFFICULTY, CANUSEREPS FROM EXERCISE WHERE "
            + "ID = ?;";
    }

    @Override
    public String deleteQuery() {
        return "DELETE FROM EXERCISE WHERE ID = ?;";
    }

    @Override
    public Exercise resultTo(ResultSet res) throws SQLException {
        int id = res.getInt("id");
        String name = res.getString("name");
        String description = res.getString("description");
        String image = res.getString("image");
        int difficulty = res.getInt("difficulty");
        List<Muscle> muscles = getExerciseMuscles(id);
        boolean canUseReps = res.getBoolean("canUseReps");
        return new Exercise(id, name, description, image, difficulty, muscles, canUseReps);
    }

    public List<Muscle> getExerciseMuscles(int id) throws SQLException {
        Connection conn = db.getConnection();
        List<Muscle> muscles = new ArrayList<>();
        String QUERY =
            "SELECT MUSCLE.NAME FROM MUSCLE INNER JOIN EXERCISEMUSCLE "
            + "ON MUSCLE.ID = EXERCISEMUSCLE.MUSCLEID WHERE EXERCISEMUSCLE.EXERCISEID = ?;";
        PreparedStatement ps = conn.prepareStatement(QUERY);
        ps.setInt(1, id);
        ResultSet res = ps.executeQuery();
        while (res.next()) {
            Muscle temp = new Muscle(res.getString("name"));
            muscles.add(temp);
        }
        ps.close();
        return Collections.unmodifiableList(muscles);
    }

    @Override
    public List<Exercise> getAll() throws SQLException {
        Connection conn = db.getConnection();
        List<Exercise> exercises = new ArrayList<>();
        String QUERY = "SELECT ID, NAME, DESCRIPTION, IMAGE, DIFFICULTY, CANUSEREPS FROM EXERCISE;";
        PreparedStatement ps = conn.prepareStatement(QUERY);
        ResultSet result = ps.executeQuery();
        while (result.next()) {
            exercises.add(resultTo(result));
        }
        ps.close();
        return Collections.unmodifiableList(exercises);
    }

    @Override
    public int insert(Exercise exo) throws SQLException {
        int result;
        Connection conn = db.getConnection();
        result = insertExercise(conn, exo);
        insertExerciseMuscles(conn, exo);
        return result;
    }

    public void insertExerciseMuscles(Connection conn, Exercise exo) throws SQLException {
        String INSERTQUERY = "INSERT INTO EXERCISEMUSCLE(EXERCISEID, MUSCLEID) VALUES (?,?);";
        for (Muscle muscle : exo.getMuscles()) {
            PreparedStatement ps = conn.prepareStatement(INSERTQUERY);
            ps.setInt(1, exo.getId());
            ps.setInt(2, muscle.getId());
            ps.executeUpdate();
            ps.close();
        }
    }

    @Override
    public int update(Exercise exo) throws SQLException {
        Connection conn = db.getConnection();
        String QUERY = "UPDATE EXERCISE SET NAME = ?, DESCRIPTION = ?, IMAGE = ?, DIFFICULTY "
                       + "= ?, CANUSEREPS = ? WHERE ID = ?";
        PreparedStatement ps = conn.prepareStatement(QUERY);
        ps.setString(1, exo.getName());
        ps.setString(2, exo.getDescription());
        ps.setString(3, exo.getImagePath());
        ps.setInt(4, exo.getDifficulty());
        ps.setBoolean(5, exo.getCanUseReps());
        ps.setInt(6, exo.getId());
        this.updateMuscles(conn, exo);
        int result = ps.executeUpdate();
        ps.close();
        return result;
    }

    public void updateMuscles(Connection conn, Exercise exo) throws SQLException {
        deleteExerciseMuscles(conn, exo.getId());
        insertExerciseMuscles(conn, exo);
    }

    public void deleteExerciseMuscles(Connection conn, int id) throws SQLException {
        String QUERY = "DELETE FROM EXERCISEMUSCLE WHERE EXERCISEID = ?;";
        PreparedStatement ps = conn.prepareStatement(QUERY);
        ps.setInt(1, id);
        ps.executeUpdate();
        ps.close();
    }

    /**
     * Insert an exercise into the database.
     *
     * @param conn The connection to the database.
     * @param exo The exercise to insert.
     * @return The number of rows affected by the insertion.
     * @throws SQLException If the insertion failed.
     */
    private int insertExercise(Connection conn, Exercise exo) throws SQLException {
        String QUERY = "INSERT INTO EXERCISE(NAME, DESCRIPTION, IMAGE, DIFFICULTY, CANUSEREPS) "
                       + "VALUES (?, ?, ?, ?, ?);";
        int result = -1;
        try (PreparedStatement ps = conn.prepareStatement(QUERY, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, exo.getName());
            ps.setString(2, exo.getDescription());
            ps.setString(3, exo.getImagePath());
            ps.setInt(4, exo.getDifficulty());
            ps.setBoolean(5, exo.getCanUseReps());
            result = ps.executeUpdate();
            if (result < 1) {
                throw new SQLException("Creating exercise failed, no rows affected.");
            }
            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) {
                exo.setId(rs.getInt(1));
            }
        }
        return result;
    }
}
