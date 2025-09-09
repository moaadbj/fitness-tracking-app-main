package ulb.db;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVRecord;
import ulb.db.Muscle.MuscleDAO;
import ulb.exceptions.CSVNotFoundException;
import ulb.models.Exercise.Exercise;
import ulb.models.Muscle.Muscle;

public class CSVReaderExercise implements CSVReader<Exercise> {
    @Override
    public final List<Exercise> readCSV(InputStream file)
        throws CSVNotFoundException, SQLException {
        try {
            List<Exercise> csvExercises = new ArrayList<>();
            Reader reader = new InputStreamReader(file);
            CSVFormat csvFormat = CSVFormat.DEFAULT.builder()
                                      .setHeader(csvHeaderExercise.class)
                                      .setSkipHeaderRecord(true)
                                      .build();
            Iterable<CSVRecord> lines = csvFormat.parse(reader);
            for (CSVRecord line : lines) {
                csvExercises.add(this.readCSVLine(line));
            }
            return csvExercises;
        } catch (IOException e) {
            throw new CSVNotFoundException("CSV file not found " + file);
        } catch (SQLException e) { throw new SQLException("Error while reading CSV file " + file); }
    }

    @Override
    public Exercise readCSVLine(CSVRecord line) throws SQLException {
        String name = line.get(csvHeaderExercise.NAME).strip();
        String description = line.get(csvHeaderExercise.DESCRIPTION).strip();
        String image = "/img/" + line.get(csvHeaderExercise.IMAGE).strip();
        int difficulty = this.difficultyStringToInt(line.get(csvHeaderExercise.DIFFICULTY).strip());
        List<String> muscles = List.of(line.get(csvHeaderExercise.MUSCLE).split(","));
        List<Muscle> musclesList = new ArrayList<>();
        for (String muscle : muscles) {
            Muscle newMuscle = this.getMuscleFromLine(muscle.strip());
            musclesList.add(newMuscle);
        }
        boolean canUseReps =
            String.valueOf(line.get(csvHeaderExercise.REPETITIONS)).strip().equals("Yes");
        return new Exercise(name, description, image, difficulty, musclesList, canUseReps);
    }

    /**
     *
     * @param name The name of the muscle that we need
     * @return The object muscle that we wanted
     * @throws SQLException If there was a problem while getting or inserting the muscle in the
     *     database
     */
    public Muscle getMuscleFromLine(String name) throws SQLException {
        MuscleDAO muscleDAO = DatabaseManager.getInstance().createMuscleDAO();
        List<String> allMuscles = muscleDAO.getAllMusclesNames();
        Muscle newMuscle;
        if (allMuscles.contains(name)) {
            newMuscle = muscleDAO.get(name);
        } else {
            newMuscle = new Muscle(name);
            muscleDAO.insert(newMuscle);
        }
        return newMuscle;
    }

    /**
     * Transform the difficulty string into an integer
     *
     * @param difficulty The difficulty of the exercise
     */
    private int difficultyStringToInt(String difficulty) {
        return switch (difficulty) {
            case "Beginner" -> 1;
            case "Intermediate" -> 2;
            case "Advanced" -> 3;
            default -> 5;
        };
    }
}

enum csvHeaderExercise {
    ID, // not used
    NAME,
    DIFFICULTY,
    MUSCLE,
    CALORIES,     // not used
    EQUIPMENT,    // not used
    REPETITIONS,  // not used
    INSTRUCTIONS, // not used
    DESCRIPTION,
    IMAGE,
}
