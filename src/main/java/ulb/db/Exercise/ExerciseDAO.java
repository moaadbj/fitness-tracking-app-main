package ulb.db.Exercise;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import ulb.db.DAO;
import ulb.models.Exercise.Exercise;
import ulb.models.Muscle.Muscle;

public interface ExerciseDAO extends DAO<Exercise> {

    /**
     * Gets a list of the muscles worked by the exercise
     *
     *
     * @param id the exercise's ID
     * @return a list of muscles name
     * @throws SQLException if the query wasn't executed properly
     */
    List<Muscle> getExerciseMuscles(int id) throws SQLException;

    /**
     * Insert in the ExerciseMuscle table the exercise's ID and the muscle's ID
     *
     * @param conn the database connection
     * @param exo the exercise
     * @throws SQLException if a query wasn't executed properly
     */
    void insertExerciseMuscles(Connection conn, Exercise exo) throws SQLException;

    Exercise resultTo(ResultSet res) throws SQLException;

    int update(Exercise exo) throws SQLException;

    /**
     * Update the muscles worked by an exercise in the database.
     *
     * @param conn the database connection
     * @param exo the modified exercise
     * @throws SQLException if a query wasn't executed properly
     */
    void updateMuscles(Connection conn, Exercise exo) throws SQLException;

    /**
     * delete all the connection between the muscles and the exercise that will be deleted
     *
     * @param conn the database connection
     * @param id the exercise ID
     * @throws SQLException if a query wasn't properly executed
     */
    void deleteExerciseMuscles(Connection conn, int id) throws SQLException;
}
