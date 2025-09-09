package ulb.db.Program;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import ulb.db.DatabaseManager;
import ulb.db.Exercise.ExerciseDAO;
import ulb.models.Exercise.Exercise;
import ulb.models.Exercise.ExerciseProgram;
import ulb.models.Program.Program;

public class ProgramDAOImpl implements ProgramDAO {

    @Override
    public Program get(int id) throws SQLException {
        Program program = ProgramDAO.super.get(id);
        if (program == null) {
            throw new SQLException("Program not found");
        }
        for (ExerciseProgram ex : this.getExsProgram(id)) {
            program.addExercise(ex);
        }
        return program;
    }

    @Override
    public Program resultTo(ResultSet res) throws SQLException {
        int id = res.getInt("ID");
        String name = res.getString("NAME");
        String description = res.getString("DESCRIPTION");
        int difficulty = res.getInt("DIFFICULTY");
        int profileId = this.getProfileId(id);
        String imagePath = res.getString("IMAGE");
        return new Program(id, profileId, name, description, difficulty, imagePath);
    }

    @Override
    public String getQuery() {
        return "SELECT * FROM Program WHERE ID = ?;";
    }

    @Override
    public String deleteQuery() {
        return "DELETE FROM Program WHERE ID = ?;";
    }

    @Override
    public List<Program> getAll() throws SQLException {
        throw new UnsupportedOperationException("Not implemented");
    }

    @Override
    public List<Program> getAll(int id) throws SQLException {
        Connection conn = db.getConnection();
        String QUERY = "SELECT * FROM ProfileProgram  WHERE profileId  = ?;";
        List<Integer> programsId = new ArrayList<>();
        List<Program> programs = new ArrayList<>();
        PreparedStatement stmt = conn.prepareStatement(QUERY);
        stmt.setInt(1, id);
        ResultSet res = stmt.executeQuery();
        while (res.next()) {
            programsId.add(res.getInt("programId"));
        }
        stmt.close();
        for (Integer programId : programsId) {
            programs.add(this.get(programId));
        }
        return Collections.unmodifiableList(programs);
    }

    @Override
    public int insert(Program t) throws SQLException {
        Connection conn = db.getConnection();
        String QUERY = "INSERT INTO Program (NAME, DESCRIPTION, DIFFICULTY, "
                       + " IMAGE) VALUES (?, ?, ?, ?);";
        PreparedStatement stmt = conn.prepareStatement(QUERY, Statement.RETURN_GENERATED_KEYS);
        setProgramInfo(stmt, t);
        int result = stmt.executeUpdate();
        ResultSet rs = stmt.getGeneratedKeys();
        if (rs.next()) {
            t.setId(rs.getInt(1));
        }
        stmt.close();
        for (ExerciseProgram ex : t.getSeries()) {
            this.insertProgramEx(ex, t.getId());
        }
        this.insertProfileProgram(t.getProfileId(), t.getId());
        return result;
    }

    @Override
    public int insertProgramEx(ExerciseProgram ex, int programId) throws SQLException {
        Connection conn = db.getConnection();
        String QUERY = "INSERT INTO ProgramExercise (PROGRAMID, EXERCISEID, NUMBEROFREPS, "
                       + "PAUSEBETWEENREPS, UNITY) "
                       + "VALUES (?, ?, ?, ?, ?);";
        PreparedStatement stmt = conn.prepareStatement(QUERY, Statement.RETURN_GENERATED_KEYS);
        stmt.setInt(1, programId);
        stmt.setInt(2, ex.getExId());
        stmt.setInt(3, ex.getRepetition());
        stmt.setInt(4, ex.getPause());
        stmt.setString(5, ex.getUnity());
        int result = stmt.executeUpdate();
        ResultSet rs = stmt.getGeneratedKeys();
        int id = -1;
        if (rs.next()) {
            id = rs.getInt(1);
        }
        ex.setId(id);
        stmt.close();
        return result;
    }

    @Override
    public int deleteExProgram(ExerciseProgram ex, int programId) throws SQLException {
        Connection conn = db.getConnection();
        String QUERY = "DELETE FROM ProgramExercise WHERE ID = ?;";
        PreparedStatement stmt = conn.prepareStatement(QUERY);
        stmt.setInt(1, ex.getId());
        int result = stmt.executeUpdate();
        stmt.close();
        return result;
    }

    @Override
    public List<ExerciseProgram> getExsProgram(int programId) throws SQLException {
        Connection conn = db.getConnection();
        String QUERY = "SELECT * FROM ProgramExercise WHERE PROGRAMID = ?;";
        PreparedStatement stmt = conn.prepareStatement(QUERY);
        stmt.setInt(1, programId);
        ResultSet res = stmt.executeQuery();
        List<ExerciseProgram> exercises = new ArrayList<>();
        while (res.next()) {
            ExerciseProgram ex;
            ex = this.resultToExercisesProgram(res);
            exercises.add(ex);
        }
        return Collections.unmodifiableList(exercises);
    }

    public int updateExProgram(ExerciseProgram ex, int programId) throws SQLException {
        Connection conn = db.getConnection();
        String QUERY =
            "UPDATE ProgramExercise SET NUMBEROFREPS = ?, PAUSEBETWEENREPS = ?, UNITY = ? WHERE "
            + "ID = ?";
        PreparedStatement stmt = conn.prepareStatement(QUERY);
        stmt.setInt(1, ex.getRepetition());
        stmt.setInt(2, ex.getPause());
        stmt.setString(3, ex.getUnity());
        stmt.setInt(4, ex.getId());
        int result = stmt.executeUpdate();
        stmt.close();
        return result;
    }

    @Override
    public int update(Program t) throws SQLException {
        Connection conn = db.getConnection();
        String QUERY = "UPDATE Program SET NAME = ?, DESCRIPTION = ?, DIFFICULTY = ?, "
                       + "IMAGE = ? WHERE ID = ?;";
        PreparedStatement stmt = conn.prepareStatement(QUERY);
        setProgramInfo(stmt, t);
        stmt.setInt(5, t.getId());
        int result = stmt.executeUpdate();
        stmt.close();
        try {
            insertOrUpdateProgramExercises(t);
            deleteProgramExercises(t);
        } catch (SQLException e) {
            if (e.getMessage().contains("UNIQUE constraint failed")) {
                throw new SQLException("Exercise already in program");
            }
        }
        return result;
    }

    @Override
    public int getId(String name) throws SQLException {
        Connection conn = db.getConnection();
        String QUERY = "SELECT ID FROM Program WHERE NAME = ?;"; // Modifier pour sélectionner
                                                                 // uniquement la colonne ID
        PreparedStatement stmt = conn.prepareStatement(QUERY);
        stmt.setString(1, name);
        ResultSet res = stmt.executeQuery();
        if (res.next()) {
            int id = res.getInt("ID");
            stmt.close();
            return id; // Retourner l'ID directement si trouvé
        } else {
            stmt.close();
            throw new SQLException(
                "Program not found"); // Lancer une exception si aucun programme n'est trouvé
        }
    }

    private int getProfileId(int programId) throws SQLException {
        Connection conn = db.getConnection();
        String QUERY = "SELECT * FROM ProfileProgram WHERE PROGRAMID = ?;";
        PreparedStatement stmt = conn.prepareStatement(QUERY);
        stmt.setInt(1, programId);
        ResultSet res = stmt.executeQuery();
        int profileId = 0;
        if (res.next()) {
            profileId = res.getInt("PROFILEID");
        }
        stmt.close();
        return profileId;
    }

    private void insertProfileProgram(int profileId, int programId) throws SQLException {
        Connection conn = db.getConnection();
        String QUERY = "INSERT INTO ProfileProgram (PROFILEID, PROGRAMID) VALUES (?, ?);";
        PreparedStatement stmt = conn.prepareStatement(QUERY);
        stmt.setInt(1, profileId);
        stmt.setInt(2, programId);
        stmt.executeUpdate();
        stmt.close();
    }

    private ExerciseProgram resultToExercisesProgram(ResultSet res) throws SQLException {
        int exId = res.getInt("EXERCISEID");
        int reps = res.getInt("NUMBEROFREPS");
        int pause = res.getInt("PAUSEBETWEENREPS");
        int id = res.getInt("ID");
        String isTimer = res.getString("UNITY");
        ExerciseDAO exDao = DatabaseManager.getInstance().createExerciseDAO();
        Exercise ex = exDao.get(exId);
        return new ExerciseProgram(id, ex, reps, pause, isTimer);
    }

    private void deleteProgramExercises(Program t) throws SQLException {
        List<ExerciseProgram> allEx = this.getExsProgram(t.getId());
        for (ExerciseProgram ex : allEx) {
            if (!t.isAlreadyInProgram(ex)) {
                this.deleteExProgram(ex, t.getId());
            }
        }
    }

    private void insertOrUpdateProgramExercises(Program t) throws SQLException {
        for (ExerciseProgram ex : t.getSeries()) {
            if (!this.alreadyInProgram(ex.getId(), t.getId())) {
                this.insertProgramEx(ex, t.getId());
            } else {
                this.updateExProgram(ex, t.getId());
            }
        }
    }

    /**
     * Check if the exercice is already in the program
     *
     * @param programId Id of the program
     * @return true if the exercise is already in the program, false otherwise
     * @throws SQLException If the query wasn't properly executed
     */
    // This function is not used because it was implemented with another structure for the table in
    // the database. Now that the structure changed it needs to be updated but in the meantime
    // there's an alternative implementation.
    private boolean alreadyInProgram(int id, int programId) throws SQLException {
        Connection conn = db.getConnection();
        String QUERY = "SELECT * FROM ProgramExercise WHERE ID= ? AND PROGRAMID = ?;";
        PreparedStatement stmt = conn.prepareStatement(QUERY);
        stmt.setInt(1, id);
        stmt.setInt(2, programId);
        ResultSet res = stmt.executeQuery();
        if (res.next()) {
            stmt.close();
            return true;
        }
        stmt.close();
        return false;
    }

    private void setProgramInfo(PreparedStatement stmt, Program t) throws SQLException {
        stmt.setString(1, t.getName());
        stmt.setString(2, t.getDescription());
        stmt.setInt(3, t.getDifficulty());
        stmt.setString(4, t.getImagePath());
    }
}
