package ulb.db;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public interface DAO<T> {

    DatabaseManager db = DatabaseManager.getInstance();

    T resultTo(ResultSet res) throws SQLException;

    /**
     * Gets data from its ID
     *
     * @param id the id of the data
     * @return the object with the corresponding ID
     * @throws SQLException if the query wasn't executed properly
     */
    default T get(int id) throws SQLException {
        Connection conn = db.getConnection();
        T object = null;
        String query = this.getQuery();
        PreparedStatement ps = conn.prepareStatement(query);
        ps.setInt(1, id);
        ResultSet result = ps.executeQuery();
        if (result.next()) {
            object = resultTo(result);
        }
        ps.close();
        return object;
    }

    String getQuery();

    String deleteQuery();

    /**
     * Gets all the date from a table in the database
     *
     * @return a list of objects
     * @throws SQLException if a query wasn't executed properly
     */
    List<T> getAll() throws SQLException;

    /**
     * Insert a new object's data into the database
     *
     * @param t the object to insert in the database
     * @return the number of rows affected by the query
     * @throws SQLException if the query wasn't properly executed
     */
    int insert(T t) throws SQLException;

    /**
     * Update an object's data in the database
     *
     * @param t the modified object
     * @return an integer allowing to know if the query was properly executed
     * @throws SQLException if a query wasn't executed properly
     */
    int update(T t) throws SQLException;

    /**
     * Deletes an object's data from the database.
     *
     * @param id the id of the object to delete
     * @throws SQLException if a query wasn't executed properly
     */
    default int delete(int id)throws SQLException {
        Connection conn = db.getConnection();
        String query = this.deleteQuery();
        PreparedStatement ps = conn.prepareStatement(query);
        ps.setInt(1, id);
        int result = ps.executeUpdate();
        ps.close();
        return result;
    }
}
