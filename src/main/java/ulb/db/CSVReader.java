package ulb.db;
import java.io.InputStream;
import java.sql.SQLException;
import java.util.List;
import org.apache.commons.csv.*;
import ulb.exceptions.CSVNotFoundException;

public interface CSVReader<T> {

    /**
     *
     * @param file The file path
     * @return a list of the object contained in the CSV file
     * @throws CSVNotFoundException If the path is incorrect or not found
     * @throws SQLException If there was a problem in the database
     */
    List<T> readCSV(InputStream file) throws CSVNotFoundException, SQLException;

    /**
     *
     * @param line a line from the CSV file
     * @return The object contained in a single line of the CSV file
     * @throws SQLException If there was a problem in the database
     */
    T readCSVLine(CSVRecord line) throws SQLException;
}
