package ulb.db;

import java.io.*;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import ulb.db.Exercise.ExerciseDAO;
import ulb.db.Exercise.ExerciseDAOImpl;
import ulb.db.Muscle.MuscleDAO;
import ulb.db.Muscle.MuscleDAOImpl;
import ulb.db.Profile.ProfileDAO;
import ulb.db.Profile.ProfileDAOImpl;
import ulb.db.Program.ProgramDAO;
import ulb.db.Program.ProgramDAOImpl;
import ulb.exceptions.CSVNotFoundException;
import ulb.models.Exercise.Exercise;

/**
 * The Database class provides methods for initializing a SQLite database,
 * and opening/closing connections.
 */
public class DatabaseManager {

    private final String url;

    private static DatabaseManager db;

    private Connection connection;

    private ExerciseDAO exDAO;

    private MuscleDAO muscleDAO;

    private ProgramDAO programDAO;

    private ProfileDAO profileDAO;

    private DatabaseManager(String url) { this.url = url; }

    public static DatabaseManager getInstance() { return DatabaseManager.getInstance(null); }

    public static DatabaseManager getInstance(String url) {
        if (DatabaseManager.db == null) {
            DatabaseManager.db = new DatabaseManager(url);
        }
        return DatabaseManager.db;
    }

    /**
     * read a sql file and returns a list of queries
     *
     * @param file the file
     * @return a list queries
     * @throws IOException if we couldn't read the file properly
     * @throws NullPointerException if the file does not exist
     */
    public static List<String> parseSqlScript(InputStream file)
        throws IOException, NullPointerException {
        BufferedReader fileReader = new BufferedReader(new InputStreamReader(file));
        List<String> queries = new ArrayList<>();
        String line;
        StringBuilder query = new StringBuilder();
        while ((line = fileReader.readLine()) != null) {
            query.append(line);
            if (line.endsWith(";")) {
                queries.add(query.toString());
                query = new StringBuilder();
            }
        }
        file.close();
        return queries;
    }

    public void openConnection() throws SQLException {
        this.connection = DriverManager.getConnection(this.url);
    }

    public Connection getConnection() { return this.connection; }

    public void closeConnection() throws SQLException { this.connection.close(); }

    /**
     * execute the queries of a sql file
     *
     * @param path the path to the file
     * @throws IOException if the file wasn't read properly
     * @throws SQLException if a query wasn't executed properly
     */
    public void executeSqlFile(InputStream path) throws IOException, SQLException {
        Connection conn = this.getConnection();
        Statement statement = conn.createStatement();
        List<String> queries = parseSqlScript(path);
        for (String query : queries) {
            statement.addBatch(query);
        }
        statement.executeBatch();
        statement.close();
    }

    public void initDB(InputStream path) throws SQLException, IOException {
        this.executeSqlFile(path);
        try {
            CSVReader<Exercise> csvReaderExercise = new CSVReaderExercise();
            List<Exercise> csvExercises =
                csvReaderExercise.readCSV(getClass().getResourceAsStream("/csv/exercises.csv"));
            ExerciseDAO exerciseDAO = this.createExerciseDAO();
            for (Exercise csvExercise : csvExercises) {
                exerciseDAO.insert(csvExercise);
            }
        } catch (SQLException e) {
            // nothing to do here, the error is because the exercise already exist
        } catch (CSVNotFoundException e) {
            // nothing to do here, the error is because the file doesn't exist
        }
    }

    public ExerciseDAO createExerciseDAO() {
        if (this.exDAO == null) {
            this.exDAO = new ExerciseDAOImpl();
        }
        return this.exDAO;
    }

    public MuscleDAO createMuscleDAO() {
        if (this.muscleDAO == null) {
            this.muscleDAO = new MuscleDAOImpl();
        }
        return this.muscleDAO;
    }

    public ProgramDAO createProgramDAO() {
        if (this.programDAO == null) {
            this.programDAO = new ProgramDAOImpl();
        }
        return this.programDAO;
    }

    public ProfileDAO createProfileDAO() {
        if (this.profileDAO == null) {
            this.profileDAO = new ProfileDAOImpl();
        }
        return this.profileDAO;
    }
}
