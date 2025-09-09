package ulb.db.Muscle;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import ulb.db.DAO;
import ulb.models.Muscle.Muscle;
public interface MuscleDAO extends DAO<Muscle> {

    /**
     * Create a Muscle object from data
     *
     * @param res the query result
     * @return a Muscle object from the data recovered from the database
     * @throws SQLException if the query wasn't executed properly
     */
    Muscle resultTo(ResultSet res) throws SQLException;

    /**
     * Gets a list of all the muscles names in the database
     *
     * @return a list of muscles name
     */
    List<String> getAllMusclesNames() throws SQLException;

    /**
     * Gets the muscle in the database
     *
     * @param name the name of the muscle
     * @return a list of muscles name
     */
    Muscle get(String name) throws SQLException;
}
