package ulb.models.Exercise;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import ulb.Mock.ExerciseMock;

public class ExerciseProgramTest {
    private ExerciseMock exMock = new ExerciseMock();

    @Test
    public void testValidExerciseProgramCreation() {
        Exercise temp = exMock.get(1);
        ExerciseProgram exProg = new ExerciseProgram(temp, 2, 2, "secs");
        assertEquals(temp.getId(), exProg.getExId(), "The id should be 1");
        assertEquals(2, exProg.getRepetition(), "The number of repetition should be 2");
        assertEquals(2, exProg.getPause(), "The number of pause should be 2");
        assertEquals("secs", exProg.getUnity(), "The unity should be secs");
        assertEquals(exProg.getDescription(), temp.getDescription(),
                     "The description should be chest");
        assertEquals(exProg.getName(), temp.getName(),
                     "The name of the ExerciseProgram should be pushups");
        assertEquals(exProg.getExerciseImage(), temp.getImagePath(),
                     "The path of the image should be /path/to/image");
    }

    @Test
    public void testTimerNotRequired() {
        Exercise temp = exMock.get(1);
        ExerciseProgram exProg = new ExerciseProgram(temp, 2, 2, "reps");
        assertFalse(exProg.isTimerRequired(),
                    "The timer is not required because the unity is reps");
    }

    @Test
    public void testInvalidUnity() {
        Exercise temp = exMock.get(1);
        assertThrows(IllegalArgumentException.class,
                     ()
                         -> new ExerciseProgram(temp, 2, 2, "random"),
                     "The ExerciseProgram can't be created because random is not a valid unity");
        ExerciseProgram exProg = new ExerciseProgram(temp, 2, 2, "secs");
        assertThrows(IllegalArgumentException.class,
                     ()
                         -> exProg.setUnity("random"),
                     "The setter should not works because random is not a valid unity");
    }

    @Test
    public void testEqualsExerciseProgram() {
        Exercise temp = exMock.get(1);
        ExerciseProgram exProg1 = new ExerciseProgram(1, temp, 2, 2, "secs");
        ExerciseProgram exProg2 = new ExerciseProgram(1, temp, 2, 2, "secs");
        assertTrue(exProg1.equals(exProg2), "The two ExerciseProgram should be identical");
    }

    @Test
    public void testNotEqualsExerciseProgram() {
        Exercise temp = exMock.get(1);
        ExerciseProgram exProg1 = new ExerciseProgram(1, temp, 2, 2, "secs");
        ExerciseProgram exProg2 = new ExerciseProgram(2, temp, 2, 2, "secs");
        assertFalse(exProg1.equals(exProg2), "The two ExerciseProgram should not be identical");
    }

    @Test
    public void testInvalidRepetitionNumber() {
        Exercise temp = exMock.get(1);
        assertThrows(
            IllegalArgumentException.class,
            ()
                -> new ExerciseProgram(temp, -1, 2, "sec"),
            "The ExerciseProgram can't be created because -1 is not a valid repetition number");
        ExerciseProgram exProg = new ExerciseProgram(temp, 2, 2, "secs");
        assertThrows(IllegalArgumentException.class,
                     ()
                         -> exProg.setRepetition(-1),
                     "The setter should not works because -1 is not a valid repetition number");
    }
}
