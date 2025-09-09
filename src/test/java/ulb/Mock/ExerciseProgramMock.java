package ulb.Mock;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import ulb.models.Exercise.ExerciseProgram;

public class ExerciseProgramMock {

    private List<ExerciseProgram> db;

    public ExerciseProgramMock() {
        this.db = new ArrayList<>();
        ExerciseMock exerciseMock = new ExerciseMock();
        this.db.add(new ExerciseProgram(1, exerciseMock.get(1), 20, 20, "reps"));
        this.db.add(new ExerciseProgram(2, exerciseMock.get(2), 20, 20, "reps"));
        this.db.add(new ExerciseProgram(3, exerciseMock.get(3), 10, 20, "reps"));
    }

    public ExerciseProgram get(int id) {
        if (id < 1 || id > this.db.size()) {
            throw new IllegalArgumentException("Invalid id for an exercise program");
        }
        return this.db.get(id - 1);
    }

    public List<ExerciseProgram> getAll() { return Collections.unmodifiableList(this.db); }
}
