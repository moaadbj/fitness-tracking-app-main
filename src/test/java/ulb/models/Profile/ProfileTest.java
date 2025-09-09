package ulb.models.Profile;

import static org.junit.jupiter.api.Assertions.*;

import java.util.Arrays;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class ProfileTest {

    private static Profile userProfile;

    @BeforeEach
    public void setUp() {
        userProfile = new Profile("Rayan");
    }

    @Test
    public void testProfileCreation() {
        assertNotNull(userProfile, "Profile was not created successfully");
    }

    @Test
    public void testDefaultProfile() {
        assertEquals("Rayan", userProfile.nickname(), "Nickname should be Rayan");
        assertEquals(Arrays.asList(0, 0, 0), userProfile.perfs(),
                     "Perfs should be [0, 0, 0] by default");
        assertEquals(Arrays.asList(0, 0, 0), userProfile.bodyData(),
                     "Body fields should be [0, 0, 0] by default");
    }

    @Test
    public void testInvalidPerfs() {
        int pushUps = -1;
        int pullUps = -1;
        int crunches = -1;
        userProfile.setPerf(pushUps, ExerciseType.PUSH_UPS);
        assertEquals(0, userProfile.maxPushUps(),
                     "Max push ups should be 0 if previously set to a negative value");
        userProfile.setPerf(pullUps, ExerciseType.PULL_UPS);
        assertEquals(0, userProfile.maxPullUps(),
                     "Max pull ups should be 0 if previously set to a negative value");
        userProfile.setPerf(crunches, ExerciseType.CRUNCHES);
        assertEquals(0, userProfile.maxCrunches(),
                     "Max crunches should be 0 if previously set to a negative value");
        List<Integer> perfs = Arrays.asList(pushUps, pullUps, crunches);
        userProfile.setPerfs(perfs);
        assertEquals(Arrays.asList(0, 0, 0), userProfile.perfs(),
                     "Perfs should be 0 if previously set to a negative value");
    }

    @Test
    public void testValidPerfs() {
        int pushUps = 10;
        int pullUps = 20;
        int crunches = 30;
        userProfile.setPerf(pushUps, ExerciseType.PUSH_UPS);
        assertEquals(userProfile.maxPushUps(), pushUps, "Max push ups should be " + pushUps);
        userProfile.setPerf(pullUps, ExerciseType.PULL_UPS);
        assertEquals(userProfile.maxPullUps(), pullUps, "Max pull ups should be " + pullUps);
        userProfile.setPerf(crunches, ExerciseType.CRUNCHES);
        assertEquals(userProfile.maxCrunches(), crunches, "Max crunches should be " + crunches);
        List<Integer> perfs = Arrays.asList(pushUps, pullUps, crunches);
        userProfile.setPerfs(perfs);
        assertEquals(userProfile.perfs(), perfs, "Perfs should be " + perfs);
    }

    @Test
    public void testInvalidIMC() {
        int weight = -1;
        int height = -1;
        userProfile.setBodyField(weight, BodyFields.WEIGHT);
        userProfile.setBodyField(height, BodyFields.HEIGHT);
        assertThrows(IllegalArgumentException.class, () -> userProfile.imc());
    }

    @Test
    public void testValidIMC() {
        int weight = 70;
        int height = 175;
        userProfile.setBodyField(weight, BodyFields.WEIGHT);
        userProfile.setBodyField(height, BodyFields.HEIGHT);
        assertEquals(Math.round(22.9), Math.round(userProfile.imc()),
                     "IMC should be 22.9 if 70kg and 1.75m");
    }

    @Test
    public void testNegativeId() {
        assertThrows(IllegalArgumentException.class,
                     ()
                         -> new Profile(-1, "name", "password", List.of(0, 0, 0), List.of(0, 0, 0)),
                     "The Profile can't be created because the id can't be negative");
        Profile profile = new Profile(1, "name", "password", List.of(0, 0, 0), List.of(0, 0, 0));
        assertThrows(IllegalArgumentException.class,
                     ()
                         -> profile.setId(-1),
                     "The setter should not works because the id can't to a negative number");
    }

    @Test
    public void testEmptyNickName() {
        assertThrows(IllegalArgumentException.class,
                     ()
                         -> new Profile(1, "", "password", List.of(0, 0, 0), List.of(0, 0, 0)),
                     "The Profile can't be created because the name can't be empty");
        Profile profile = new Profile(1, "name", "password", List.of(0, 0, 0), List.of(0, 0, 0));
        assertThrows(IllegalArgumentException.class,
                     ()
                         -> profile.setNickname(""),
                     "The setter should not works because the name can't be empty");
    }

    @Test
    public void testNotCorrectPassword() {
        Profile profile = new Profile("name");
        assertFalse(profile.isCorrectPassword("notCorrectPassword"),
                    "The password should not match");
    }

    @Test
    public void testCorrectPassword() {
        Profile profile = new Profile("name");
        assertTrue(profile.isCorrectPassword("password"), "The password should match");
    }

    @Test
    public void testInvalidBodyFields() {
        int weight = -1;
        int height = -1;
        int age = -1;
        userProfile.setBodyField(weight, BodyFields.WEIGHT);
        assertEquals(0, userProfile.weight(),
                     "Weight should be 0 if previously set to a negative value");
        userProfile.setBodyField(height, BodyFields.HEIGHT);
        assertEquals(0, userProfile.height(),
                     "Height should be 0 if previously set to a negative value");
        userProfile.setBodyField(age, BodyFields.AGE);
        assertEquals(0, userProfile.age(), "Age should be 0 if previously set to a negative value");
        List<Integer> bodyFields = Arrays.asList(weight, height, age);
        userProfile.setBodyFields(bodyFields);
        assertEquals(Arrays.asList(0, 0, 0), userProfile.bodyData(),
                     "Body fields should be [0, 0, 0] if previously set to a negative value");
    }

    @Test
    public void testValidBodyFields() {
        int weight = 70;
        int height = 175;
        int age = 25;
        userProfile.setBodyField(weight, BodyFields.WEIGHT);
        assertEquals(userProfile.weight(), weight, "Weight should be " + weight);
        userProfile.setBodyField(height, BodyFields.HEIGHT);
        assertEquals(userProfile.height(), height, "Height should be " + height);
        userProfile.setBodyField(age, BodyFields.AGE);
        assertEquals(userProfile.age(), age, "Age should be " + age);
        List<Integer> bodyFields = Arrays.asList(weight, height, age);
        userProfile.setBodyFields(bodyFields);
        assertEquals(userProfile.bodyData(), bodyFields, "Body fields should be " + bodyFields);
    }

    @Test
    public void testInvalidNickname() {
        String nickname = "";
        assertThrows(IllegalArgumentException.class,
                     () -> userProfile.setNickname(nickname), "The nickname should not be empty");
    }

    @Test
    public void testInvalidPassword() {
        String password = "";
        assertThrows(IllegalArgumentException.class,
                     () -> userProfile.setPassword(password), "The password should not be empty");
    }
}
