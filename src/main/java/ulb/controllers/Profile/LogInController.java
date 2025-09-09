package ulb.controllers.Profile;

import static ulb.views.FxmlStrings.PROFILE_LOGIN_VIEW;

import java.sql.SQLException;
import javafx.fxml.FXMLLoader;
import javafx.stage.Stage;
import ulb.controllers.GenericController;
import ulb.views.Profile.ProfileLogInViewController;

public class LogInController
    extends GenericController implements ProfileLogInViewController.LogInListener {

    public interface LogInChecker {
        void checkLogIn(String userName, String password) throws SQLException;
    }

    private final LogInChecker profileMenuListener;

    private final String userName;

    public LogInController(Stage stage, LogInChecker profileMenuListener, String userName) {
        super();
        this.stage = stage;
        this.profileMenuListener = profileMenuListener;
        this.userName = userName;
    }

    /**
     * @param password The password to check.
     */
    public void logInUser(String password) throws SQLException {
        profileMenuListener.checkLogIn(userName, password);
    }

    @Override
    protected void setViewController(FXMLLoader loader) {
        ProfileLogInViewController viewController = loader.getController();
        viewController.setListener(this);
    }

    @Override
    protected String getFxmlPath() {
        return PROFILE_LOGIN_VIEW.getFxmlString();
    }
}
