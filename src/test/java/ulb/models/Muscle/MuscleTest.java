package ulb.models.Muscle;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import ulb.Mock.MuscleDAOMock;

public class MuscleTest {
    MuscleDAOMock mockMuscle = new MuscleDAOMock();

    /**
     * Test if the equals method returns true when the two muscles have the same name
     */
    @Test
    public void testSameNameEquals() {
        Muscle muscle1 = mockMuscle.get(1);
        Muscle muscle2 = new Muscle(muscle1.getName());
        assertTrue(muscle1.equals(muscle2), "Muscles with the same name should be equals");
    }

    /**
     * Test if the equals method returns false when the two muscles have different names
     */
    @Test
    public void testDiffNameNotEquals() {
        Muscle muscle1 = mockMuscle.get(1);
        Muscle muscle2 = mockMuscle.get(2);
        assertFalse(muscle1.equals(muscle2), "Muscles with different names should not be equals");
    }

    @Test
    public void testNegativeId() {
        assertThrows(
            IllegalArgumentException.class,
            () -> new Muscle(-1, "chest"), "An exception should be thrown when the id is negative");
    }

    @Test
    public void testZeroId() {
        assertThrows(
            IllegalArgumentException.class,
            () -> new Muscle(0, "chest"), "An exception should be thrown when the id is zero");
    }

    @Test
    public void testEmptyName() {
        assertThrows(IllegalArgumentException.class,
                     () -> new Muscle(""), "An exception should be thrown when the name is empty");
    }

    @Test
    public void testNullName() {
        assertThrows(IllegalArgumentException.class,
                     () -> new Muscle(null), "An exception should be thrown when the name is null");
    }

    @Test
    public void testEqualsNotSameName() {
        Muscle temp1 = mockMuscle.get(1);
        Muscle temp2 = mockMuscle.get(2);
        assertFalse(temp1.equals(temp2.getName()),
                    "The names of the two muscles should not be identical");
    }

    @Test
    public void testEqualsSameName() {
        Muscle temp1 = mockMuscle.get(1);
        Muscle temp2 = new Muscle(temp1.getName());
        assertTrue(temp1.equals(temp2.getName()),
                   "The names of the two muscles should be identical");
    }
}
