package ulb.models.Exercise;

import java.security.InvalidParameterException;
import java.util.Arrays;

public class ExerciseProgram {

    private final Exercise exercise;

    private final String name;

    private int repetition;

    private final int pause;

    private int id;

    private String unity;

    public ExerciseProgram(Exercise exercise, int repetition, int pause, String unity) {
        this.exercise = exercise;
        this.name = exercise.getName();
        this.setRepetition(repetition);
        this.pause = pause;
        this.setUnity(unity);
    }

    public ExerciseProgram(int id, Exercise exercise, int repetition, int pause, String unity) {
        this(exercise, repetition, pause, unity);
        this.id = id;
    }

    public int getExId() { return this.exercise.getId(); }

    public int getId() { return this.id; }

    public String getName() { return this.name; }

    public int getRepetition() { return this.repetition; }

    public int getPause() { return this.pause; }

    public String getDescription() { return this.exercise.getDescription(); }

    public String getUnity() { return this.unity; }

    public boolean getCanUseReps() { return this.exercise.getCanUseReps(); }

    public void setRepetition(int reps) {
        if (reps <= 0)
            throw new InvalidParameterException("Un exercice doit être exécuté au moin 1 fois");
        this.repetition = reps;
    }

    public boolean isTimerRequired() { return this.unity.equals("secs"); }

    public boolean equals(ExerciseProgram ep) { return this.id == ep.id; }

    public void setId(int id) { this.id = id; }

    public String getExerciseImage() { return this.exercise.getImagePath(); }

    public void setUnity(String newUnity) {
        if (Arrays.asList("secs", "reps").contains(newUnity)) {
            unity = newUnity;
        } else {
            throw new InvalidParameterException("The unity should be either secs or reps");
        }
    }
}
