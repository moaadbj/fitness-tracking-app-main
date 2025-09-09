package ulb.models.Program;

import java.security.InvalidParameterException;
import java.util.ArrayList;
import java.util.List;
import ulb.models.Exercise.ExerciseProgram;

public class Program {

    private List<ExerciseProgram> series;

    private int currentExerciseIndex;

    private int id;

    private int profileId;

    private String name;

    private final String description;

    private String imagePath;

    private int difficulty;

    private boolean isPaused;

    public Program(int id, int profileId, String name, String description, int difficulty,
                   String imagePath) {
        this(name, profileId, description, difficulty, new ArrayList<>(), imagePath);
        this.setId(id);
        this.isPaused = false;
    }

    public Program(String name, int userId, String description, int difficulty,
                   List<ExerciseProgram> series, String imagePath) {
        this.setName(name);
        this.setProfileId(userId);
        this.description = description;
        this.setDifficulty(difficulty);
        this.setSeries(series);
        this.setImagePath(imagePath);
        this.currentExerciseIndex = 0;
    }

    /**
     * This copy constructor was created to fix an issue with the program's series passing the index
     * variable by reference and incrementing it in the original program when it was incremented in
     * the copied program.
     * @param newProgram the program we use to create the new program
     */
    public Program(Program newProgram) {
        this(newProgram.id, newProgram.profileId, newProgram.name, newProgram.description,
             newProgram.difficulty, newProgram.imagePath);
        this.series = new ArrayList<>(newProgram.series);
    }

    public void setName(String name) {
        if (name == null || name.isEmpty())
            throw new IllegalArgumentException("The name of the program should not be empty");
        this.name = name;
    }

    public int getId() { return this.id; }

    public void setId(int id) throws IllegalArgumentException {
        if (id <= 0)
            throw new IllegalArgumentException(
                "The id of the program should not be negative or null");
        this.id = id;
    }

    public int getProfileId() { return profileId; }

    public void setProfileId(int userId) throws IllegalArgumentException {
        if (userId <= 0)
            throw new IllegalArgumentException("The id of the user should not be negative");
        this.profileId = userId;
    }

    public int getLength() { return this.series.size(); }

    public String getName() { return this.name; }

    public String getDescription() { return this.description; }

    public void addExercise(ExerciseProgram serie) { this.series.add(serie); }

    public void removeExercise(ExerciseProgram serie) { this.series.remove(serie); }

    public void setDifficulty(int difficulty) throws InvalidParameterException {
        if (difficulty >= 6 || difficulty < 1)
            throw new IllegalArgumentException("The difficulty must be between 1 and 5");
        this.difficulty = difficulty;
    }

    /**
     * Verify if an exercise is in the program using ExercisesProgram's Id
     * @param exercisesProgram the exerciseProgram we need to check
     * @return true/false
     */
    public boolean isAlreadyInProgram(ExerciseProgram exercisesProgram) {
        for (ExerciseProgram ep : this.series) {
            if (exercisesProgram.equals(ep)) {
                return true;
            }
        }
        return false;
    }

    public void setNbrReps(int index, int reps) { this.series.get(index).setRepetition(reps); }

    public List<ExerciseProgram> getSeries() { return this.series; }

    public void setSeries(final List<ExerciseProgram> series) throws IllegalArgumentException {
        if (series == null)
            throw new IllegalArgumentException("The series should not be null");
        this.series = new ArrayList<>(series);
    }

    public int getDifficulty() { return this.difficulty; }

    public String getImagePath() { return this.imagePath; }

    public void setImagePath(String newImagePath) { this.imagePath = newImagePath; }

    public int getCurrentExerciseIndex() { return this.currentExerciseIndex; }

    public void nextExercise() { this.currentExerciseIndex++; }

    public void previousExercise() { this.currentExerciseIndex--; }

    public void setCurrentExerciseIndex(int i) { this.currentExerciseIndex = i; }

    public boolean isProgramPaused() { return this.isPaused; }

    public void pauseProgram() { this.isPaused = true; }

    public void resumeProgram() { this.isPaused = false; }

    public final ExerciseProgram getCurrentExercise() {
        return this.series.get(this.currentExerciseIndex);
    }

    public boolean isLastExercise() { return this.currentExerciseIndex == this.series.size() - 1; }
}
