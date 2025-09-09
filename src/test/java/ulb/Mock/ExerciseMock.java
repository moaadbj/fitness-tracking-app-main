package ulb.Mock;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import ulb.models.Exercise.Exercise;

public class ExerciseMock {

    private List<Exercise> db;

    public ExerciseMock() {
        this.db = new ArrayList<>();
        MuscleDAOMock muscleDAOMock = new MuscleDAOMock();
        this.db.add(
            new Exercise(1, "pushups", "chest", "/path/to/image", 2, muscleDAOMock.getAll(), true));
        this.db.add(
            new Exercise(2, "pullups", "back", "/path/to/image", 4, muscleDAOMock.getAll(), true));
        this.db.add(
            new Exercise(3, "situps", "chest", "/path/to/image", 2, muscleDAOMock.getAll(), true));
    }

    public Exercise get(int id) {
        if (id < 1 || id > this.db.size()) {
            throw new IllegalArgumentException("Invalid id");
        }
        return this.db.get(id - 1);
    }

    public List<Exercise> getAll() { return Collections.unmodifiableList(this.db); }
}
