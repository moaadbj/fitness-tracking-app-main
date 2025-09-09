package ulb.models.Exercise;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import ulb.Mock.MuscleDAOMock;
import ulb.models.Muscle.Muscle;

/**
 * This class is a template to show an estimation of how the test
 * will be implemented while waiting for the database to be finished.
 * Attributes :
 * private static Database db;
 */
public class ExerciseTest {
    private MuscleDAOMock muscleDAOMock;

    @BeforeEach
    public void setup() {
        this.muscleDAOMock = new MuscleDAOMock();
    }

    /**
     * Check if the difficulty is between 1 and 5.
     * @throws IllegalArgumentException If the difficulty is not between 1 and 5
     */
    @Test
    public void notNegativeDifficulty() {
        List<Muscle> tempMuscles = this.muscleDAOMock.getAll();
        assertThrows(
            IllegalArgumentException.class,
            () -> new Exercise("test", "Description", "/path/to/image", -1, tempMuscles, true));
        Exercise tempEx =
            new Exercise("test", "Description", "/path/to/image", 5, tempMuscles, true);
        assertThrows(IllegalArgumentException.class,
                     ()
                         -> tempEx.setDifficulty(-1),
                     "The difficulty of the exercise should not be negative");
    }

    @Test
    public void notEmptyName() {
        List<Muscle> tempMuscles = this.muscleDAOMock.getAll();
        assertThrows(IllegalArgumentException.class,
                     () -> new Exercise("", "Description", "/path/to/image", 1, tempMuscles, true));
        Exercise tempEx =
            new Exercise("test", "Description", "/path/to/image", 5, tempMuscles, true);
        assertThrows(IllegalArgumentException.class,
                     () -> tempEx.setName(""), "The name of the exercise should not be empty");
    }

    @Test
    public void notNegativeID() {
        List<Muscle> tempMuscles = this.muscleDAOMock.getAll();
        assertThrows(
            IllegalArgumentException.class,
            () -> new Exercise(-1, "test", "Description", "/path/to/image", 1, tempMuscles, true));
        Exercise tempEx =
            new Exercise("test", "Description", "/path/to/image", 5, tempMuscles, true);
        assertThrows(IllegalArgumentException.class,
                     () -> tempEx.setId(-1), "The id of the exercise should not be negative");
    }

    @Test
    public void testValidExerciseCreation() {
        List<Muscle> muscles = this.muscleDAOMock.getAll();
        Exercise exercise =
            new Exercise(1, "Bicep Curl", "Description", "image.jpg", 3, muscles, true);

        assertEquals(1, exercise.getId());
        assertEquals("Bicep Curl", exercise.getName());
        assertEquals("Description", exercise.getDescription());
        assertEquals("image.jpg", exercise.getImagePath());
        assertEquals(3, exercise.getDifficulty());
        assertEquals(muscles, exercise.getMuscles());
    }

    @Test
    public void testMuscleListNotNull() {
        assertThrows(
            IllegalArgumentException.class,
            () -> new Exercise(1, "Bicep Curl", "Description", "image.jpg", 3, null, true));
    }

    /**
     * Test if we do not detect a resource path if it is not one.
     */
    @Test
    public void testIsResourcePath() {
        List<Muscle> muscles = this.muscleDAOMock.getAll();
        Exercise exercise =
            new Exercise(1, "Bicep Curl", "Description", "squat.png", 3, muscles, true);
        assertFalse(exercise.isResourcePath(),
                    "The image path is not a resource path but was detected as one");
    }

    /**
     * Test if we can detect a resource path if it is one.
     */
    @Test
    public void testIsResourcePathWithResource() {
        List<Muscle> muscles = this.muscleDAOMock.getAll();
        Exercise exercise =
            new Exercise(1, "Bicep Curl", "Description", "/img/squats.png", 3, muscles, true);
        assertTrue(exercise.isResourcePath(),
                   "The image path is a resource path but was not detected");
    }
}
