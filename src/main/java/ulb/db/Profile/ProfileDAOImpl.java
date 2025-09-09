package ulb.db.Profile;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import ulb.models.Profile.Profile;

public class ProfileDAOImpl implements ProfileDAO {

    @Override
    public Profile resultTo(ResultSet res) throws SQLException {
        List<Integer> perfs = new ArrayList<>();
        List<Integer> bodyData = new ArrayList<>();
        String nickname = res.getString("nickname");
        String password = res.getString("password");
        int id = res.getInt("id");
        bodyData.add(res.getInt("age"));
        bodyData.add(res.getInt("weight"));
        bodyData.add(res.getInt("height"));
        perfs.add(res.getInt("maxPushUps"));
        perfs.add(res.getInt("maxPullUps"));
        perfs.add(res.getInt("maxCrunches"));
        return new Profile(id, nickname, password, perfs, bodyData);
    }

    @Override
    public String getQuery() {
        return "SELECT * FROM Profile WHERE id = ?;";
    }

    @Override
    public String deleteQuery() {
        return "DELETE FROM Profile WHERE id = ?;";
    }

    @Override
    public Profile get(String nickname) throws SQLException {
        Connection conn = db.getConnection();
        Profile profile = null;
        String query = "SELECT * FROM Profile WHERE nickname = ?";
        PreparedStatement ps = conn.prepareStatement(query);
        ps.setString(1, nickname);
        ResultSet res = ps.executeQuery();
        if (res.next()) {
            profile = resultTo(res);
        }
        return profile;
    }

    @Override
    public List<Profile> getAll() throws SQLException {
        Connection conn = db.getConnection();
        List<Profile> profiles = new ArrayList<>();
        String query = "SELECT * FROM Profile";
        PreparedStatement ps = conn.prepareStatement(query);
        ResultSet res = ps.executeQuery();
        while (res.next()) {
            profiles.add(this.resultTo(res));
        }
        return Collections.unmodifiableList(profiles);
    }

    @Override
    public int insert(Profile profile) throws SQLException {
        Connection conn = db.getConnection();
        String query =
            "INSERT INTO Profile(nickname, password, age,"
            + " weight, height, maxPushUps, maxPullUps, maxCrunches) VALUES (?,?,?,?,?,?,?,?)";
        PreparedStatement ps = conn.prepareStatement(query);
        setProfileInfo(ps, profile);
        int rowsAffected = ps.executeUpdate();
        ResultSet generatedKeys = ps.getGeneratedKeys();
        if (generatedKeys.next()) {
            int generatedId = generatedKeys.getInt(1);
            profile.setId(generatedId);
        }
        ps.close();
        return rowsAffected;
    }

    @Override
    public int update(Profile profile) throws SQLException {
        Connection conn = db.getConnection();
        String query = "UPDATE Profile set nickname = ?, password = ?, age = ?, weight = ?, "
                       + "height = ?, maxPushUps = ?,"
                       + " maxPullUps = ?, maxCrunches = ? WHERE id = ?";
        PreparedStatement ps = conn.prepareStatement(query);
        setProfileInfo(ps, profile);
        ps.setInt(9, profile.getId());
        int res = ps.executeUpdate();
        ps.close();
        return res;
    }

    private void setProfileInfo(PreparedStatement ps, Profile profile) throws SQLException {
        ps.setString(1, profile.nickname());
        ps.setString(2, profile.getPassword());
        ps.setInt(3, profile.age());
        ps.setInt(4, profile.weight());
        ps.setInt(5, profile.height());
        ps.setInt(6, profile.maxPushUps());
        ps.setInt(7, profile.maxPullUps());
        ps.setInt(8, profile.maxCrunches());
    }
}
