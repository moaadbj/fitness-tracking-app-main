package ulb.db.Program;

import static org.junit.jupiter.api.Assertions.*;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import ulb.Mock.ExerciseMock;
import ulb.Mock.ExerciseProgramMock;
import ulb.db.DatabaseManager;
import ulb.db.Exercise.ExerciseDAO;
import ulb.db.Profile.ProfileDAO;
import ulb.models.Exercise.Exercise;
import ulb.models.Exercise.ExerciseProgram;
import ulb.models.Profile.Profile;
import ulb.models.Program.Program;

public class ProgramDAOTest {
    private DatabaseManager db;
    private ProgramDAO programDAO;
    private ProfileDAO profileDAO;
    private ExerciseDAO exerciseDAO;

    /**
     * This method allows to initialize the database before each test.
     *
     * @throws IOException
     */
    @BeforeEach
    public void initDb() throws SQLException, IOException {
        String url = "jdbc:sqlite:test_db.sqlite";
        this.db = DatabaseManager.getInstance(url);
        this.db.openConnection();
        this.db.executeSqlFile(getClass().getResourceAsStream("/sql/database.sql"));
        this.exerciseDAO = DatabaseManager.getInstance().createExerciseDAO();
        this.programDAO = DatabaseManager.getInstance().createProgramDAO();
        this.profileDAO = DatabaseManager.getInstance().createProfileDAO();
        Profile profile = new Profile("Test");
        this.profileDAO.insert(profile);
    }

    /**
     * Check if the insertion of a program in the database is working.
     *
     * @throws SQLException If the SQL request was not executed correctly
     */
    @Test
    public void insertInDb() throws SQLException {
        Program tempProg = new Program(1, 1, "progName", "description here", 4, "/path/to/image");
        // Check if the query does not throw the SQLException
        assertDoesNotThrow(() -> this.programDAO.insert(tempProg));
        Program prog = this.programDAO.get(tempProg.getId());
        assertNotNull(prog, "The program was not inserted correctly, It is null");
    }

    /**
     * Check if the insertion of a program with the same name in the database is not working.
     *
     * @throws SQLException If the SQL request was not executed correctly
     */
    @Test
    public void checkCopyInDb() throws SQLException {
        Program tempProg1 = new Program(1, 1, "progName", "description here", 4, "/path/to/image");
        Program tempProg2 = new Program(2, 1, "progName", "description here", 4, "/path/to/image");
        this.programDAO.insert(tempProg1);
        // Have to fail because they have the same name
        assertThrows(SQLException.class,
                     () -> this.programDAO.insert(tempProg2), "The program was inserted twice");
    }

    /**
     * Check if the deletion of a program in the database is working.
     *
     * @throws SQLException If the SQL request was not executed correctly
     */
    @Test
    public void deleteInDb() throws SQLException {
        Program tempProg1 = new Program(1, 1, "progName", "description here", 4, "/path/to/image");
        this.programDAO.insert(tempProg1);
        this.programDAO.delete(tempProg1.getId());
        assertThrows(
            SQLException.class,
            () -> this.programDAO.get(tempProg1.getId()), "The deleted program is in the db");
    }

    /**
     * Check if the update of a program in the database is working.
     *
     * @throws SQLException             If the SQL request was not executed correctly
     */
    @Test
    public void updateInDb() throws SQLException {
        Program tempProg = new Program(1, 1, "progName", "description here", 4, "/path/to/image");
        this.programDAO.insert(tempProg);
        tempProg.setName("testUpdate2");
        this.programDAO.update(tempProg);
        Program newProg = this.programDAO.get(tempProg.getId());
        assertNotNull(newProg, "The program was not updated correctly");
        assertEquals(newProg.getName(), "testUpdate2",
                     "The program's name was not updated correctly");
    }

    /**
     * Check if a program with a good profile id is not inserted in the db.
     *
     * @throws SQLException
     */
    @Test
    public void testInsertedProgramExisting() throws SQLException {
        Program tempProg = new Program(1, 1, "progName", "description here", 4, "/path/to/image");
        assertDoesNotThrow(
            () -> this.programDAO.insert(tempProg), "There is a problem in the insert");
        assertEquals(1, this.programDAO.getAll(1).size(),
                     "The program is not in the ProfileProgram table");
    }

    /**
     * Check if a program with a wrong profile id is not inserted in the db.
     *
     * @throws SQLException
     */
    @Test
    public void testInsertedProgramNotExisting() throws SQLException {
        Program tempProg =
            new Program(1, 31034, "progName", "description here", 4, "/path/to/image");
        assertThrows(
            SQLException.class,
            () -> this.programDAO.insert(tempProg), "There is a profile with the id 31034");
        assertEquals(
            0, this.programDAO.getAll(1).size(),
            "The program is in the ProfileProgram table, even that the profiel does not exist");
    }

    /**
     * Check if when we delete a program, it deletes also the profileProgram associated with it
     *
     * @throws SQLException
     */
    @Test
    public void testDeleteExistingProfileProgram() throws SQLException {
        Program tempProg = new Program(1, 1, "progName", "description here", 4, "/path/to/image");
        assertDoesNotThrow(
            () -> this.programDAO.insert(tempProg), "There is a problem in the insert");
        assertDoesNotThrow(
            () -> this.programDAO.delete(1), "There is a problem with the deletion of the program");
        assertEquals(0, this.programDAO.getAll(1).size(), "The ProfileProgram is in the db");
    }

    /**
     * Check if when we delete a profile, it deletes also the profileProgram associated with it
     *
     * @throws SQLException
     */
    @Test
    public void testDeleteExistingProfile() throws SQLException {
        Program tempProg = new Program(1, 1, "progName", "description here", 4, "/path/to/image");
        assertDoesNotThrow(
            () -> this.programDAO.insert(tempProg), "There is a problem in the insert");
        assertDoesNotThrow(
            () -> this.profileDAO.delete(1), "There is a problem with the deletion of the profile");
        assertEquals(0, this.programDAO.getAll(1).size(), "The ProfileProgram is in the db");
    }

    /**
     *Check if there is a not an error when we insert a program with not existing exercises
     *
     * @throws SQLException
     * @throws IOException
     */
    @Test
    public void testInsertWithExercises() throws SQLException {
        ExerciseMock exerciseMock = new ExerciseMock();
        ExerciseProgramMock exerciseProgramMock = new ExerciseProgramMock();
        List<Exercise> exerciseList = exerciseMock.getAll();
        for (Exercise exercise : exerciseList) {
            assertDoesNotThrow(()
                                   -> this.exerciseDAO.insert(exercise),
                               "There is a problem with the insertion of the exercise");
        }
        Program tempProg = new Program("Prog", 1, "description", 3, exerciseProgramMock.getAll(),
                                       "/path/to/image");
        assertDoesNotThrow(
            () -> this.programDAO.insert(tempProg), "There is a problem in the insert");
        assertEquals(tempProg.getSeries().size(), this.programDAO.getExsProgram(1).size(),
                     "The exercisePrograms are not the same");
    }

    /**
     * Check if there is an error when we insert a program with not existing exercises
     */
    @Test
    public void testInsertingNotExistingExercises() {
        ExerciseProgramMock exerciseProgramMock = new ExerciseProgramMock();
        Program tempProg = new Program("Prog", 1, "description", 3, exerciseProgramMock.getAll(),
                                       "/path/to/image");
        assertThrows(SQLException.class,
                     ()
                         -> this.programDAO.insert(tempProg),
                     "This program was inserted with existing exercises");
    }

    /**
     * Check if when we delete an exercise, it is also deleted in the exercise table
     *
     * @throws SQLException
     */
    @Test
    public void testDeleteExercise() throws SQLException {
        ExerciseMock exerciseMock = new ExerciseMock();
        ExerciseProgramMock exerciseProgramMock = new ExerciseProgramMock();
        List<Exercise> exerciseList = exerciseMock.getAll();
        for (Exercise exercise : exerciseList) {
            assertDoesNotThrow(()
                                   -> this.exerciseDAO.insert(exercise),
                               "There is a problem with the insertion of the exercise");
        }
        Program tempProg = new Program("Prog", 1, "description", 3, exerciseProgramMock.getAll(),
                                       "/path/to/image");
        assertDoesNotThrow(
            () -> this.programDAO.insert(tempProg), "There is a problem in the insert");
        assertDoesNotThrow(()
                               -> this.exerciseDAO.delete(1),
                           "There is a problem with the deletion of the exercise");
        List<ExerciseProgram> exercisePrograms = this.programDAO.getExsProgram(1);
        for (ExerciseProgram exerciseProgram : exercisePrograms) {
            assertNotEquals(exerciseMock.get(1).getName(), exerciseProgram.getName(),
                            "The exercise is still in the table");
        }
    }

    /**
     * Check if when we add an exercise to the program, it is also added into the table
     *
     * @throws SQLException
     */
    @Test
    public void testAddExerciseOfProgram() throws SQLException {
        this.testInsertWithExercises();
        ExerciseMock exerciseMock = new ExerciseMock();
        Program tempProg = this.programDAO.get(1);
        ExerciseProgram newExProg = new ExerciseProgram(exerciseMock.get(1), 10, 10, "secs");
        tempProg.addExercise(newExProg);
        assertDoesNotThrow(
            () -> this.programDAO.update(tempProg), "There is an error with the program update");
        List<ExerciseProgram> exerciseProgramList = this.programDAO.getExsProgram(1);
        List<ExerciseProgram> tempExerciseProgramList = tempProg.getSeries();
        assertEquals(tempProg.getSeries().size(), exerciseProgramList.size(),
                     "The exercisepProgram lists should have the same size");
        for (int i = 0; i < exerciseProgramList.size(); i++) {
            assertEquals(exerciseProgramList.get(i).getName(),
                         tempExerciseProgramList.get(i).getName());
        }
    }

    /**
     * Test if when we delete an exercise from the program, it is also deleted inside the table
     *
     * @throws SQLException If the SQL request was not executed correctly
     */
    @Test
    public void testDeleteExerciseOfProgram() throws SQLException {
        this.testInsertWithExercises();
        Program tempProg = this.programDAO.get(1);
        ExerciseProgram exerciseProgram = tempProg.getSeries().get(0);
        assertDoesNotThrow(()
                               -> tempProg.removeExercise(exerciseProgram),
                           "There was an error while deleting the exercise");
        assertDoesNotThrow(
            () -> this.programDAO.update(tempProg), "There is an error with the program update");
        List<ExerciseProgram> exerciseProgramList = this.programDAO.getExsProgram(1);
        List<ExerciseProgram> tempExerciseProgramList = tempProg.getSeries();
        assertEquals(tempProg.getSeries().size(), exerciseProgramList.size(),
                     "The exercisepProgram lists should have the same size");
        for (int i = 0; i < exerciseProgramList.size(); i++) {
            assertEquals(exerciseProgramList.get(i).getName(),
                         tempExerciseProgramList.get(i).getName(),
                         "The exerciss list of the db and updated program are not the same");
        }
    }

    /**
     * Test we can get all the programs of a profile
     *
     * @throws SQLException If the SQL request was not executed correctly
     */
    @Test
    public void testGetAll() throws SQLException {
        Program tempProg1 = new Program(1, 1, "progName", "description here", 4, "/path/to/image");
        Program tempProg2 = new Program(2, 1, "progName2", "description here", 4, "/path/to/image");
        this.programDAO.insert(tempProg1);
        this.programDAO.insert(tempProg2);
        List<Program> programs = this.programDAO.getAll(1);
        assertEquals(2, programs.size(), "The programs are not the same");
    }

    /**
     * Test that if we add and delete an exercise from a program, the program is updated correctly
     *
     * @throws SQLException If the SQL request was not executed correctly
     */
    @Test
    public void testAddAndDeleteExerciseOfProgram() throws SQLException {
        this.testInsertWithExercises();
        ExerciseMock exerciseMock = new ExerciseMock();
        Program tempProg = this.programDAO.get(1);
        ExerciseProgram exToAdd = new ExerciseProgram(exerciseMock.get(1), 10, 10, "secs");
        assertDoesNotThrow(
            () -> tempProg.addExercise(exToAdd), "There was an error while adding the exercise");
        ExerciseProgram exToDelete = tempProg.getSeries().get(0);
        assertDoesNotThrow(()
                               -> tempProg.removeExercise(exToDelete),
                           "There was an error while deleting the exercise");
        assertDoesNotThrow(
            () -> this.programDAO.update(tempProg), "There is an error with the program update");
        List<ExerciseProgram> exerciseProgramList = this.programDAO.getExsProgram(1);
        List<ExerciseProgram> tempExerciseProgramList = tempProg.getSeries();
        assertEquals(tempProg.getSeries().size(), exerciseProgramList.size(),
                     "The exercisepProgram lists should have the same size");
        for (int i = 0; i < exerciseProgramList.size(); i++) {
            assertEquals(exerciseProgramList.get(i).getName(),
                         tempExerciseProgramList.get(i).getName(),
                         "The exerciss list of the db and updated program are not the same");
        }
    }

    /**
     * This method allows to reset the database after each test.
     * Code example :
     * db.resetDatabase();
     *
     * @throws SQLException
     * @throws IOException
     */
    @AfterEach
    void resetDb() throws IOException, SQLException {
        this.db = DatabaseManager.getInstance("jdbc:sqlite:test_db.sqlite");
        this.db.executeSqlFile(getClass().getResourceAsStream("/sql/reset.sql"));
        this.db.closeConnection();
    }
}
