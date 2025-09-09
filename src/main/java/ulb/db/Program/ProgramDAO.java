package ulb.db.Program;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import ulb.db.DAO;
import ulb.exceptions.InvalidDatabaseParameter;
import ulb.models.Exercise.ExerciseProgram;
import ulb.models.Program.Program;

public interface ProgramDAO extends DAO<Program> {

    /**
     * Get all Program for a specific user
     *
     * @param id User's id
     * @throws SQLException If an error occurs while executing the query
     */
    List<Program> getAll(int id) throws SQLException;

    /**
     * Update an exercise configuration for a program
     *
     * @param ex The id of the Exercise
     * @param programId The id of the Program
     * @throws SQLException If an error occurs while executing the query
     * @throws InvalidDatabaseParameter
     */
    int updateExProgram(ExerciseProgram ex, int programId) throws SQLException;

    /**
     * Delete an exercise configuration for a program
     *
     * @param ex The id of the Exercise
     * @param programId The id of the Program
     * @throws SQLException If an error occurs while executing the query
     */
    int deleteExProgram(ExerciseProgram ex, int programId) throws SQLException;

    /**
     * Get all exercises for a program
     *
     * @param programId The id of the Program
     * @throws SQLException If an error occurs while executing the query
     */
    List<ExerciseProgram> getExsProgram(int programId) throws SQLException;

    /**
     * Insert an exercise into a program
     *
     * @param ex Exercise to insert
     * @param programId The id of the Program
     * @throws SQLException If an error occurs while executing the query
     */
    int insertProgramEx(ExerciseProgram ex, int programId) throws SQLException;

    int getId(String name) throws SQLException;

    Program resultTo(ResultSet res) throws SQLException;
}
