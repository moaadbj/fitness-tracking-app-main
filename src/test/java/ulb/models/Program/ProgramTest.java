package ulb.models.Program;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import ulb.Mock.ExerciseProgramMock;
import ulb.models.Exercise.ExerciseProgram;

public class ProgramTest {

    private ExerciseProgramMock exerciseProgramMock;

    @BeforeEach
    public void setUp() {
        this.exerciseProgramMock = new ExerciseProgramMock();
    }

    /**
     * Test if an exercise is added to the program
     */
    @Test
    public void testAddExercise() {
        final Program program =
            new Program(1, 1, "Push and Pull", "Intense Training", 3, "/path/to/image");

        program.addExercise(this.exerciseProgramMock.get(1));
        program.addExercise(this.exerciseProgramMock.get(2));
        program.addExercise(this.exerciseProgramMock.get(3));

        assertEquals(3, program.getLength(), "The program should have 3 exercises");
    }

    /**
     * Test if the correct exercise is added to the program
     */
    @Test
    public void testIsAlreadyInProgram() {
        final Program program =
            new Program(1, 1, "Push and Pull", "Intense Training", 3, "/path/to/image");

        ExerciseProgram tempExpProg = this.exerciseProgramMock.get(1);
        program.addExercise(tempExpProg);
        assertTrue(program.isAlreadyInProgram(tempExpProg),
                   "The program should have the inserted exercise");
    }

    /**
     * Test if the correct exercise is removed from the program
     */
    @Test
    public void testRemoveExercise() {
        final Program program =
            new Program(1, 1, "Push and Pull", "Intense Training", 3, "/path/to/image");

        program.setSeries(this.exerciseProgramMock.getAll());

        program.removeExercise(this.exerciseProgramMock.get(2));

        assertEquals(2, program.getLength(), "The program should have 2 exercises");
    }

    /**
     * Test if the removed exercise is not in the program
     */
    @Test
    public void testRemovedNotInProgram() {
        final Program program =
            new Program(1, 1, "Push and Pull", "Intense Training", 3, "/path/to/image");

        program.setSeries(this.exerciseProgramMock.getAll());

        program.removeExercise(this.exerciseProgramMock.get(2));

        assertFalse(program.isAlreadyInProgram(this.exerciseProgramMock.get(2)),
                    "The program should not have the removed exercise");
    }

    /**
     * Test if the program is created correctly
     */
    @Test
    public void testValidProgramCreation() {
        Program program =
            new Program(1, 1, "Push and Pull", "Intense Training", 3, "/path/to/image");
        program.setSeries(exerciseProgramMock.getAll());
        assertEquals(1, program.getId(), "The program id should be 1");
        assertEquals(1, program.getProfileId(), "The profile id should be 1");
        assertEquals("Push and Pull", program.getName(),
                     "The program name should be Push and Pull");
        assertEquals("Intense Training", program.getDescription(),
                     "The program description should be Intense Training");
        assertEquals(3, program.getDifficulty(), "The program difficulty should be 3");
        assertEquals("/path/to/image", program.getImagePath(),
                     "The program image path should be /path/to/image");
        assertEquals(3, program.getLength(), "The program should have 3 exercises");
        assertEquals(exerciseProgramMock.getAll(), program.getSeries(),
                     "The program should have the same exercises as the mock");
    }

    /**
     * Test if the program is created correctly using a copy constructor
     */
    @Test
    public void testValidProgramCreationCopyConstructor() {
        Program program =
            new Program(1, 1, "Push and Pull", "Intense Training", 3, "/path/to/image");
        program.setSeries(exerciseProgramMock.getAll());
        Program copy = new Program(program);
        assertEquals(program.getId(), copy.getId(), "The program id should be 1");
        assertEquals(program.getProfileId(), copy.getProfileId(), "The profile id should be 1");
        assertEquals(program.getName(), copy.getName(), "The program name should be Push and Pull");
        assertEquals(program.getDescription(), copy.getDescription(),
                     "The program description should be Intense Training");
        assertEquals(program.getDifficulty(), copy.getDifficulty(),
                     "The program difficulty should be 3");
        assertEquals(program.getImagePath(), copy.getImagePath(),
                     "The program image path should be /path/to/image");
        assertEquals(program.getLength(), copy.getLength(), "The program should have 3 exercises");
        assertEquals(program.getSeries(), copy.getSeries(),
                     "The program should have the same exercises as the mock");
    }

    /**
     * Test if the program is created correctly with an empty list
     */
    @Test
    public void testSeriesNotNull() {
        assertThrows(
            IllegalArgumentException.class,
            ()
                -> new Program("Push and Pull", 1, "Intense Training", 3, null, "/path/to/image"),
            "The constructor should not set with an null list");
        Program program =
            new Program(1, 1, "Push and Pull", "Intense Training", 3, "/path/to/image");
        assertThrows(IllegalArgumentException.class,
                     () -> program.setSeries(null), "The setter should not set with an null list");
    }

    /**
     * Test if the program is created correctly with an empty list
     */
    @Test
    public void testProgramIdNotNegative() {
        assertThrows(
            IllegalArgumentException.class,
            ()
                -> new Program(-1, 1, "Push and Pull", "Intense Training", 3, "/path/to/image"),
            "The id of the program should not be negative");
        Program program =
            new Program(1, 1, "Push and Pull", "Intense Training", 3, "/path/to/image");
        assertThrows(IllegalArgumentException.class,
                     ()
                         -> program.setId(-1),
                     "The setter should not set with a program id with an id less than 1");
    }

    /**
     * Test if the id of a user is not negative
     */
    @Test
    public void testProfileIdNotNegative() {
        assertThrows(
            IllegalArgumentException.class,
            ()
                -> new Program(1, -1, "Push and Pull", "Intense Training", 3, "/path/to/image"),
            "The id of the user should not be negative");
        Program program =
            new Program(1, 1, "Push and Pull", "Intense Training", 3, "/path/to/image");
        assertThrows(IllegalArgumentException.class, () -> program.setProfileId(-1));
    }

    /**
     * Test if the difficulty is not negative
     */
    @Test
    public void testDifficultyNotNegative() {
        assertThrows(
            IllegalArgumentException.class,
            () -> new Program(1, 1, "Push and Pull", "Intense Training", -1, "/path/to/image"));
        Program program =
            new Program(1, 1, "Push and Pull", "Intense Training", 3, "/path/to/image");
        assertThrows(IllegalArgumentException.class, () -> program.setDifficulty(-1));
    }

    /**
     * Test if the difficulty is not greater than 5
     */
    @Test
    public void testDifficultyNotGreaterThanFive() {
        assertThrows(
            IllegalArgumentException.class,
            ()
                -> new Program(1, 1, "Push and Pull", "Intense Training", 6, "/path/to/image"),
            "The difficulty must be between 1 and 5");
        Program program =
            new Program(1, 1, "Push and Pull", "Intense Training", 3, "/path/to/image");
        assertThrows(IllegalArgumentException.class,
                     ()
                         -> program.setDifficulty(6),
                     "The setter should not set with a value greater than 5");
    }

    /**
     * Test if the name of the program is not empty
     */
    @Test
    public void testProgramNameNotEmpty() {
        assertThrows(IllegalArgumentException.class,
                     () -> new Program(1, 1, "", "Intense Training", 3, "/path/to/image"));
    }

    /**
     * Test if the name of the program is not null
     */
    @Test
    public void testProgramNameNotNull() {
        assertThrows(IllegalArgumentException.class,
                     () -> new Program(1, 1, null, "Intense Training", 3, "/path/to/image"));
    }

    /**
     * Test if the current exercise is the first one
     */
    @Test
    public void testCurrentExercise() {
        Program program =
            new Program(1, 1, "Push and Pull", "Intense Training", 3, "/path/to/image");
        program.setSeries(exerciseProgramMock.getAll());
        assertEquals(exerciseProgramMock.get(1), program.getCurrentExercise(),
                     "The current exercise should be the first one");
    }

    /**
     * Test if the current exercise is the second one
     */
    @Test
    public void testNextExercise() {
        Program program =
            new Program(1, 1, "Push and Pull", "Intense Training", 3, "/path/to/image");
        program.setSeries(exerciseProgramMock.getAll());
        int currentExerciseIndex = 0;
        program.nextExercise();
        assertEquals(exerciseProgramMock.get(2), program.getCurrentExercise(),
                     "The current exercise should be the second one");
        assertEquals(currentExerciseIndex + 1, program.getCurrentExerciseIndex(),
                     "The current exercise index should be 1");
    }

    /**
     * Test if the current exercise is the first one after one next and one previous
     */
    @Test
    public void testPreviousExercise() {
        Program program =
            new Program(1, 1, "Push and Pull", "Intense Training", 3, "/path/to/image");
        program.setSeries(exerciseProgramMock.getAll());
        int currentExerciseIndex = 0;
        program.nextExercise();
        program.previousExercise();
        assertEquals(exerciseProgramMock.get(1), program.getCurrentExercise(),
                     "The current exercise should be the first one");
        assertEquals(currentExerciseIndex, program.getCurrentExerciseIndex(),
                     "The current exercise index should be 1");
    }

    /**
     * Test if the current exercise is the last one after two next
     */
    @Test
    public void testIsLastExercise() {
        Program program =
            new Program(1, 1, "Push and Pull", "Intense Training", 3, "/path/to/image");
        program.setSeries(exerciseProgramMock.getAll());
        assertFalse(program.isLastExercise(), "The current exercise is not the last one");
        program.nextExercise();
        assertFalse(program.isLastExercise(), "The current exercise is not the last one");
        program.nextExercise();
        assertTrue(program.isLastExercise(), "The current exercise is the last one");
    }

    @Test
    public void testPauseProgram() {
        Program program =
            new Program(1, 1, "Push and Pull", "Intense Training", 3, "/path/to/image");
        program.pauseProgram();
        assertTrue(program.isProgramPaused(), "The program should be paused");
    }

    @Test
    public void testResumeProgram() {
        Program program =
            new Program(1, 1, "Push and Pull", "Intense Training", 3, "/path/to/image");
        program.pauseProgram();
        program.resumeProgram();
        assertFalse(program.isProgramPaused(), "The program should not be paused");
    }
}
