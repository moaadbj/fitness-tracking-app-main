package ulb.views.Profile;

import java.sql.SQLException;
import javafx.fxml.FXML;
import javafx.scene.control.PasswordField;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import ulb.views.GenericViewController;
import ulb.views.Profile.ProfileLogInViewController.LogInListener;

/**
 * FXML Controller class for the profile log in view.
 * This class is responsible for handling the user input and
 * passing it to the controller when needed.
 *
 */
public class ProfileLogInViewController extends GenericViewController<LogInListener> {

    public interface LogInListener {
        void logInUser(String string) throws SQLException;
    }

    @FXML private PasswordField passwordField;

    /**
     * This method is called when the user clicks the log in button.
     */
    @FXML
    void logInUser() throws SQLException {
        this.listener.logInUser(passwordField.getText());
    }

    @FXML
    void onKeyPressed(KeyEvent event) throws SQLException {
        if (event.getCode() == KeyCode.ENTER) {
            this.listener.logInUser(passwordField.getText());
        }
    }
}