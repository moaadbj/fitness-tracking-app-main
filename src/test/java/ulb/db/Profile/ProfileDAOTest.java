package ulb.db.Profile;

import static org.junit.jupiter.api.Assertions.*;

import java.io.IOException;
import java.sql.SQLException;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import ulb.db.DatabaseManager;
import ulb.models.Profile.Profile;

public class ProfileDAOTest {
    private DatabaseManager db;
    private ProfileDAO profileDAO;

    /**
     * This method allows to initialize the database before each test
     * @throws IOException If the database doesn't exist
     * @throws SQLException If the SQL request was not executed correctly
     */
    @BeforeEach
    public void initDb() throws SQLException, IOException {
        String url = "jdbc:sqlite:test_db.sqlite";
        this.db = DatabaseManager.getInstance(url);
        this.db.openConnection();
        this.db.executeSqlFile(getClass().getResourceAsStream("/sql/database.sql"));
        this.profileDAO = DatabaseManager.getInstance().createProfileDAO();
    }

    /**
     * Check if the insertion of a profile in the database is working.
     * @throws SQLException If the SQL request was not executed correctly
     */
    @Test
    public void insertInDb() throws SQLException {
        Profile profile = new Profile("defaultProfile");
        assertDoesNotThrow(
            () -> this.profileDAO.insert(profile), "The query should not raise any error");
        Profile temp = this.profileDAO.get(profile.getId());
        assertNotNull(temp, "The profile  was not inserted correctly. It is null");
    }

    /**
     * Check if the insertion of a profile with the same name in the database is not working.
     * @throws SQLException If the SQL request was not executed correctly
     */
    @Test
    public void checkCopyInDb() throws SQLException {
        Profile profile1 = new Profile("defaultProfile");
        Profile profile2 = new Profile("defaultProfile");
        this.profileDAO.insert(profile1);
        // Will fails because they have the same name
        assertThrows(SQLException.class,
                     () -> this.profileDAO.insert(profile2), "The profile was inserted twice");
    }

    /**
     * Check if the deletion of a profile in the database is working.
     * @throws SQLException If the SQL request was not executed correctly
     */
    @Test
    public void deleteInDb() throws SQLException {
        Profile profile = new Profile("defaultProfile");
        this.profileDAO.insert(profile);
        this.profileDAO.delete(profile.getId());
        assertNull(this.profileDAO.get(profile.getId()), "The profile was not deleted correctly");
    }

    /**
     * Check if the update of an exercise in the database is working.
     *
     * @throws SQLException If the SQL request was not executed correctly
     */
    @Test
    public void updateInDb() throws SQLException {
        Profile profile = new Profile("defaultProfile");
        this.profileDAO.insert(profile);
        profile.setNickname("newName");
        this.profileDAO.update(profile);
        Profile profileTest = this.profileDAO.get(profile.getId());
        assertNotNull(profileTest, "The profile was not updated correctly");
        assertEquals(profileTest.nickname(), "newName",
                     "The profile's name was not updated correctly");
    }

    /**
     * This method allows to reset the database after each test.
     * Code example :
     * db.resetDatabase();
     * @throws SQLException If the SQL request was not executed correctly
     * @throws IOException If the database doesn't exist
     */
    @AfterEach
    void resetDb() throws IOException, SQLException {
        this.db = DatabaseManager.getInstance("jdbc:sqlite:test_db.sqlite");
        this.db.executeSqlFile(getClass().getResourceAsStream("/sql/reset.sql"));
        this.db.closeConnection();
    }
}
