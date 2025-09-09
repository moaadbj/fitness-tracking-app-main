package ulb.db.Profile;

import java.sql.ResultSet;
import java.sql.SQLException;
import ulb.db.DAO;
import ulb.models.Profile.Profile;

public interface ProfileDAO extends DAO<Profile> {
    Profile resultTo(ResultSet res) throws SQLException;

    Profile get(String nickname) throws SQLException;

    int update(Profile profile) throws SQLException;
}