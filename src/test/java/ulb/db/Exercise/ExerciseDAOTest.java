package ulb.db.Exercise;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import ulb.db.DatabaseManager;
import ulb.db.Muscle.MuscleDAO;
import ulb.exceptions.InvalidDatabaseParameter;
import ulb.models.Exercise.Exercise;
import ulb.models.Muscle.Muscle;

/**
 * This class is a template to show an estimation of how the test
 * will be implemented while waiting for the database to be finished.
 * Attributes :
 * private static Database db;
 */
public class ExerciseDAOTest {

    private DatabaseManager db;

    private ExerciseDAO exerciseDAO;

    private MuscleDAO muscleDAO;

    /**
     * This method allows to initialize the database before each tests.
     * @throws IOException if the db isn't initialized properly
     */
    @BeforeEach
    public void initDb() throws SQLException, IOException {
        String url = "jdbc:sqlite:test_db.sqlite";
        this.db = DatabaseManager.getInstance(url);
        this.db.openConnection();
        this.db.executeSqlFile(getClass().getResourceAsStream("/sql/database.sql"));
        this.exerciseDAO = DatabaseManager.getInstance().createExerciseDAO();
        this.muscleDAO = DatabaseManager.getInstance().createMuscleDAO();
    }

    /**
     * Check if the insertion of an exercise in the database is working.
     * @throws SQLException If the SQL request was not executed correctly
     */
    @Test
    public void insertInDb() throws SQLException {
        List<Muscle> tempMuscles = this.muscleDAO.getAll();
        Exercise tempEx =
            new Exercise("Pompes", "Description", "/path/to/image", 5, tempMuscles, true);
        // Check if the query does not throw the SQLException
        assertDoesNotThrow(() -> this.exerciseDAO.insert(tempEx));
        Exercise exo = this.exerciseDAO.get(tempEx.getId());
        assertNotNull(exo, "The exercise was not inserted correctly. It is null");
    }

    /**
     * Check if the insertion of an exercise with the same name in the database is not working.
     * @throws SQLException If the SQL request was not executed correctly
     */
    @Test
    public void checkCopyInDb() throws SQLException {
        List<Muscle> tempMuscles = this.muscleDAO.getAll();
        Exercise tempExUn =
            new Exercise("testDuplicata", "Description", "/path/to/image", 5, tempMuscles, true);
        Exercise tempExDeux =
            new Exercise("testDuplicata", "Description", "/path/to/image", 5, tempMuscles, true);
        this.exerciseDAO.insert(tempExUn);
        // Will fails because they have the same name
        assertThrows(SQLException.class,
                     () -> this.exerciseDAO.insert(tempExDeux), "The exercise was inserted twice");
    }

    /**
     * Check if the deletion of an exercise in the database is working.
     * @throws SQLException If the SQL request was not executed correctly
     */
    @Test
    public void deleteInDb() throws SQLException {
        List<Muscle> tempMuscles = this.muscleDAO.getAll();
        Exercise tempExUn =
            new Exercise("testDelete", "Description", "/path/to/image", 5, tempMuscles, true);
        this.exerciseDAO.insert(tempExUn);
        this.exerciseDAO.delete(tempExUn.getId());
        assertNull(this.exerciseDAO.get(tempExUn.getId()),
                   "The exercise was not deleted correctly");
    }

    /**
     * Check if the update of an exercise in the database is working.
     *
     * @throws SQLException If the SQL request was not executed correctly
     * @throws InvalidDatabaseParameter If the parameter is not valid for the database's table
     */
    @Test
    public void updateInDb() throws SQLException {
        List<Muscle> tempMuscles = this.muscleDAO.getAll();
        Exercise tempExUn =
            new Exercise("testUpdate", "Description", "/path/to/image", 5, tempMuscles, true);
        this.exerciseDAO.insert(tempExUn);
        tempExUn.setName("testUpdate2");
        this.exerciseDAO.update(tempExUn);
        Exercise exo = this.exerciseDAO.get(tempExUn.getId());
        assertNotNull(exo, "The exercise was not updated correctly");
        assertEquals(exo.getName(), "testUpdate2", "The exercise's name was not updated correctly");
    }

    /**
     * Check if the difficulty is between 1 and 5.
     * @throws SQLException If the SQL request was not executed correctly
     * @throws IllegalArgumentException If the difficulty is not between 1 and 5
     */
    @Test
    public void notNegativeDifficulty() throws SQLException {
        List<Muscle> tempMuscles = this.muscleDAO.getAll();
        assertThrows(
            IllegalArgumentException.class,
            () -> new Exercise("test", "Description", "/path/to/image", -1, tempMuscles, true));
        Exercise tempEx =
            new Exercise("test", "Description", "/path/to/image", 5, tempMuscles, true);
        assertThrows(IllegalArgumentException.class,
                     ()
                         -> tempEx.setDifficulty(-1),
                     "The difficulty of the exercise should not be negative");
        ;
    }

    /**
     * Check if we insert an exercise with existing muscles.
     * @throws SQLException
     */
    @Test
    public void existingMuscles() throws SQLException {
        List<Muscle> tempMuscles = this.muscleDAO.getAll();
        Exercise tempEx =
            new Exercise("test", "Description", "/path/to/image", 5, tempMuscles, true);
        assertDoesNotThrow(()
                               -> this.exerciseDAO.insert(tempEx),
                           "You tried to insert an exercise with nonexisting muscles");
    }

    /**
     * This method allows to reset the database after each test.
     * Code example :
     * db.resetDatabase();
     * @throws SQLException If the SQL request was not executed correctly
     * @throws IOException If the db isn't reset properly
     */
    @AfterEach
    void resetDb() throws IOException, SQLException {
        this.db = DatabaseManager.getInstance("jdbc:sqlite:test_db.sqlite");
        this.db.executeSqlFile(getClass().getResourceAsStream("/sql/reset.sql"));
        this.db.closeConnection();
    }
}
