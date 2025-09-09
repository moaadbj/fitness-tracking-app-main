package ulb.db.Muscle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;

import java.io.IOException;
import java.sql.SQLException;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import ulb.db.DatabaseManager;
import ulb.models.Muscle.Muscle;

public class MuscleDAOTest {

    private DatabaseManager db;

    private MuscleDAO muscleDAO;

    @BeforeEach
    public void initDb() throws SQLException, IOException {
        String url = "jdbc:sqlite:test_db.sqlite";
        this.db = DatabaseManager.getInstance(url);
        this.db.openConnection();
        this.db.executeSqlFile(getClass().getResourceAsStream("/sql/database.sql"));
        this.muscleDAO = DatabaseManager.getInstance().createMuscleDAO();
    }

    /**
     * Test if we can get a muscle that exists in the database
     *
     * @throws SQLException If there is an error with the sql query
     */
    @Test
    public void testGetExistingMuscle() throws SQLException {
        assertNotNull(this.muscleDAO.get("Biceps"),
                      "The muscle Biceps should exist in the database");
    }

    /**
     * Test if we can get all muscles from the database and if the list is not null
     *
     * @throws SQLException if there is an error with the sql query
     */
    @Test
    public void testNonNullGetAllMuscles() throws SQLException {
        assertNotNull(this.muscleDAO.getAll(), "The default list of muscles should not be null");
    }

    /**
     * Test if we can get all muscles names from the database and if the list is not null
     *
     * @throws SQLException if there is an error with the sql query
     */
    @Test
    public void testNonNullGetAllMusclesNames() throws SQLException {
        assertNotNull(this.muscleDAO.getAllMusclesNames(),
                      "The default list of muscles names should not be null");
    }

    /**
     * Test if we can get a muscle that does not exist in the database
     *
     * @throws SQLException If there is an error with the sql query
     */
    @Test
    public void testGetNonExistingMuscle() throws SQLException {
        assertNull(this.muscleDAO.get("NonExistingMuscle"),
                   "The muscle NonExistingMuscle should not exist in the database");
    }

    @Test
    public void testDeleteMuscle() throws SQLException {
        this.muscleDAO.delete(1);
        assertNull(this.muscleDAO.get(1),
                   "The muscle with id 1 should not exist in the database after deletion");
    }

    @Test
    public void testUpdateMuscle() throws SQLException {
        Muscle muscle = this.muscleDAO.get(1);
        Muscle updatedMuscle = new Muscle(muscle.getId(), "UpdatedMuscle");
        this.muscleDAO.update(updatedMuscle);
        assertNotNull(this.muscleDAO.get("UpdatedMuscle"),
                      "The muscle UpdatedMuscle should exist in the database after update");
        assertEquals(this.muscleDAO.get("UpdatedMuscle").getId(), muscle.getId(),
                     "The muscle UpdatedMuscle should have the same id as the muscle with id 1");
    }

    @AfterEach
    public void resetDb() throws SQLException, IOException {
        this.db = DatabaseManager.getInstance("jdbc:sqlite:test_db.sqlite");
        this.db.executeSqlFile(getClass().getResourceAsStream("/sql/reset.sql"));
        this.db.closeConnection();
    }
}
