package ulb.models.Profile;

import java.security.InvalidParameterException;
import java.util.EnumMap;
import java.util.List;

/**
 * Represents the profile of a user with his performances and body field
 * The performances are represented as a list of integers that the max number of the users can do of
 * each exercise
 * The body field are represented as a list of integers that represent the height, the weight and
 * the age of the user
 */
public class Profile {

    private int id;

    private String password;

    private EnumMap<ExerciseType, Integer> perfs;

    private EnumMap<BodyFields, Integer> bodyFields;

    private String nickname;

    public Profile(final String nickname, String password, final List<Integer> perfs,
                   final List<Integer> bodyField) {
        this.setNickname(nickname);
        this.setPassword(password);
        this.setDefaultList();
        this.setPerfs(perfs);
        this.setBodyFields(bodyField);
    }

    public Profile(int id, final String nickname, String password, final List<Integer> perfs,
                   final List<Integer> bodyField) {
        this(nickname, password, perfs, bodyField);
        this.setId(id);
    }

    /** Default constructor */
    public Profile(final String nickname) {
        this(nickname, "password", List.of(0, 0, 0), List.of(0, 0, 0));
    }

    /**
     * Set the Performance of the user according to the exercise type
     *
     * @param value The value of the performance
     * @param ex The exercise type
     */
    public void setPerf(int value, final ExerciseType ex) {
        value = this.checkValue(value);
        this.perfs.put(ex, value);
    }

    /**
     * Set the id of the user
     * @param id the id of the user
     */
    public void setId(int id) {
        if (id <= 0) {
            throw new InvalidParameterException("The id can't be less or equal to 0");
        }
        this.id = id;
    }

    /**
     * Get the id of the user
     * @return the id of the user
     */
    public int getId() { return this.id; }

    /**
     * Set all the performances data of the user
     *
     * @param perfs All the performances formatted as (pushUps, pullUps, crunches)
     */
    public void setPerfs(final List<Integer> perfs) {
        final List<ExerciseType> idxs = List.of(ExerciseType.values());
        for (int i = 0; i < perfs.size(); i++) {
            this.setPerf(perfs.get(i), idxs.get(i));
        }
    }

    /**
     * Set the body field of the user according to the body type (height, weight, age, ...)
     *
     * @param value The value of the body field
     * @param bodyField The type of the body field
     */
    public void setBodyField(int value, final BodyFields bodyField) {
        value = this.checkValue(value);
        this.bodyFields.put(bodyField, value);
    }

    /**
     * Set all the body fields of the user
     *
     * @param bodyFields All the body field formatted as (height, weight, age)
     */
    public void setBodyFields(final List<Integer> bodyFields) {
        final List<BodyFields> idxs = List.of(BodyFields.values());
        for (int i = 0; i < bodyFields.size(); i++) {
            this.setBodyField(bodyFields.get(i), idxs.get(i));
        }
    }

    /**
     * Get the max number of push ups the user can do
     *
     * @return the max number of push ups
     */
    public int maxPushUps() { return this.perfs.get(ExerciseType.PUSH_UPS); }

    /**
     * Get the max number of pull ups the user can do
     *
     * @return the max number of pull ups
     */
    public int maxPullUps() { return this.perfs.get(ExerciseType.PULL_UPS); }

    /**
     * Get the max number of crunches the user can do
     *
     * @return the max number of crunches
     */
    public int maxCrunches() { return this.perfs.get(ExerciseType.CRUNCHES); }

    /**
     * Get the weight of the user
     *
     * @return the weight of the user
     */
    public int weight() { return this.bodyFields.get(BodyFields.WEIGHT); }

    /**
     * Get the height of the user
     *
     * @return the height of the user
     */
    public int height() { return this.bodyFields.get(BodyFields.HEIGHT); }

    /**
     * Get the age of the user
     *
     * @return the age of the user
     */
    public int age() { return this.bodyFields.get(BodyFields.AGE); }

    /**
     * Get the performances of the user
     *
     * @return the performances of the user
     */
    public List<Integer> perfs() { return this.perfs.values().stream().toList(); }

    /**
     * Get the body field of the user
     *
     * @return the body fields of the user
     */
    public List<Integer> bodyData() { return this.bodyFields.values().stream().toList(); }

    /**
     * Get the IMC of the user
     *
     * @return The IMC of the user
     * @throws IllegalArgumentException If the weight or the height is not set
     */
    public double imc() throws IllegalArgumentException {
        if (this.weight() == 0 || this.height() == 0) {
            throw new IllegalArgumentException(
                "You must set the weight and the height of the user");
        }
        final double height = (double)this.height() / 100;
        final double weight = this.weight();
        return weight / (height * height);
    }

    /**
     * Get the nickname of the user
     *
     * @return The nickname of the user
     */
    public String nickname() { return this.nickname; }

    public void setNickname(String newNickname) {
        if (newNickname.isEmpty()) {
            throw new IllegalArgumentException("The name of a profile can't be empty");
        }
        this.nickname = newNickname;
    }

    public void setPassword(String newPassword) {
        if (newPassword.isEmpty()) {
            throw new IllegalArgumentException("The password of a profile can't be empty");
        }
        this.password = newPassword;
    }

    public String getPassword() { return this.password; }

    public boolean isCorrectPassword(String testPassword) {
        return this.password.equals(testPassword);
    }

    /**
     * This method aims to set the default values for the performances and the body field lists
     * It just fills the lists with 0 according to the number of elements in the enums
     */
    private void setDefaultList() {
        this.perfs = new EnumMap<>(ExerciseType.class);
        this.bodyFields = new EnumMap<>(BodyFields.class);
        for (final ExerciseType ex : ExerciseType.values()) {
            this.perfs.put(ex, 0);
        }
        for (final BodyFields bd : BodyFields.values()) {
            this.bodyFields.put(bd, 0);
        }
    }

    /**
     * Check if the value is negative and set it to the default value if it is
     *
     * @param value Value we want to check
     * @return The value if it is positive, the default value otherwise
     */
    private int checkValue(int value) {
        if (value < 0) {
            value = 0;
        }
        return value;
    }
}
