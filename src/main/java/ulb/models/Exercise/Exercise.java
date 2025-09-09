package ulb.models.Exercise;

import java.io.File;
import java.net.URL;
import java.util.List;
import ulb.models.Muscle.Muscle;

public class Exercise {

    private int id;

    private String name;

    private String description;

    private String imagePath;

    private int difficulty;

    private List<Muscle> muscles;

    private boolean canUseReps;

    public Exercise(final int id, final String name, final String description,
                    final String imagePath, final int difficulty, final List<Muscle> muscles,
                    boolean canUseReps) {
        this(name, description, imagePath, difficulty, muscles, canUseReps);
        this.setId(id);
    }

    public Exercise(final String name, final String description, final String imagePath,
                    final int difficulty, final List<Muscle> muscles, boolean canUseReps) {
        this.setName(name);
        this.setDescription(description);
        this.setImagePath(imagePath);
        this.setDifficulty(difficulty);
        this.setMuscles(muscles);
        this.setCanUseReps(canUseReps);
    }

    public int getId() { return this.id; }

    public String getName() { return this.name; }

    public String getDescription() { return this.description; }

    public String getImagePath() { return this.imagePath; }

    public int getDifficulty() { return this.difficulty; }

    public List<Muscle> getMuscles() { return this.muscles; }

    public boolean getCanUseReps() { return this.canUseReps; }

    public void setId(final int newId) throws IllegalArgumentException {
        if (newId <= 0) {
            throw new IllegalArgumentException("The id must be a positive integer.");
        }
        this.id = newId;
    }

    public boolean isResourcePath() {
        // This means that the image path is a resource path
        URL url = getClass().getResource(this.imagePath);
        return url != null;
    }

    public boolean imagePathExists() {
        if (this.isResourcePath()) {
            // This means that the image path is a resource path
            return true;
        }
        File file = new File(this.imagePath);
        // the file path exists
        return file.exists() && !file.isDirectory();
    }

    public void setName(final String name) {
        if (name == null || name.isEmpty()) {
            throw new IllegalArgumentException("The name must not be empty.");
        }
        this.name = name;
    }

    public void setDescription(final String description) { this.description = description; }

    public void setImagePath(final String imagePath) { this.imagePath = imagePath; }

    public void setDifficulty(final int difficulty) throws IllegalArgumentException {
        if (difficulty < 1 || difficulty > 5) {
            throw new IllegalArgumentException("The difficulty must be between 1 and 5.");
        }
        this.difficulty = difficulty;
    }

    public void setMuscles(final List<Muscle> muscles) throws IllegalArgumentException {
        if (muscles == null) {
            throw new IllegalArgumentException("The muscles list must not be null.");
        }
        this.muscles = muscles;
    }

    public void setCanUseReps(boolean value) { this.canUseReps = value; }

    @Override
    public String toString() {
        return this.name;
    }
}
