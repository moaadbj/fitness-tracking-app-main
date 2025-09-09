package ulb.Mock;
import java.sql.SQLException;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import ulb.models.Muscle.Muscle;

public class MuscleDAOMock {
    private List<Muscle> muscleList = Arrays.asList(
        new Muscle(1, "Biceps"), new Muscle(2, "Triceps"), new Muscle(3, "Pectoraux"));

    public List<Muscle> getAll() { return Collections.unmodifiableList(muscleList); }

    public Muscle get(int id) {
        if (id < muscleList.size() && id > 0) {
            return muscleList.get(id - 1); // -1 because the id 0 can't be attriated
        } else {
            throw new UnsupportedOperationException("Id not present in the Mock");
        }
    }

    public Muscle get(String name) throws SQLException {
        for (Muscle muscle : muscleList) {
            if (muscle.getName().equals(name)) {
                return muscle;
            }
        }
        throw new UnsupportedOperationException("Name not present in the Mock");
    }
}
