package ulb.controllers.Application;
import java.io.IOException;
import java.sql.SQLException;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.stage.Stage;
import ulb.controllers.Profile.ProfileMenuController;
import ulb.db.DatabaseManager;
import ulb.db.Profile.ProfileDAO;
import ulb.exceptions.FxmlNotFoundException;
import ulb.models.Profile.Profile;

public class App extends Application implements ProfileMenuController.LogInListenerChecker {

    private ProfileDAO profileDAO;

    Stage primaryStage;

    ProfileMenuController profileController;

    DatabaseManager db;

    public static void main(String[] args) { launch(args); }

    @Override
    public void start(Stage primaryStage) {
        try {
            this.startDb();
            this.profileDAO = DatabaseManager.getInstance().createProfileDAO();
            this.primaryStage = primaryStage;
            this.profileController = new ProfileMenuController(primaryStage, this);
            this.profileController.show();
        } catch (FxmlNotFoundException e) {
            this.showErrorMessageAndExit("Unable to load the graphical interface.");
        } catch (SQLException e) {
            this.showErrorMessageAndExit("Unable to connect to the database.");
        } catch (IOException | NullPointerException e) {
            this.showErrorMessageAndExit("Unable to initialize the database.");
        }
        this.primaryStage.setTitle("Gym App");
        this.primaryStage.show();
    }

    /**
     * Check if the username and password are correct and launch the main menu if they are.
     * Otherwise, show an error.
     * @param userName The username to check.
     * @param password The password to check.
     * @return profile if the username and password are correct, null otherwise.
     * @throws SQLException if the profile isn't found
     */
    @Override
    public Profile getProfile(String userName, String password) throws SQLException {
        Profile profile = profileDAO.get(userName);
        if (profile.isCorrectPassword(password)) {
            return profile;
        } else {
            return null;
        }
    }

    @Override
    public void onCheckLogIn(String userName, String password) throws SQLException {
        Profile profile = this.getProfile(userName, password);
        if (profile != null) {
            this.profileController.hideLogInStage();
            this.launchMainMenu(profileDAO.get(userName));
        } else {
            this.profileController.badLogIn();
        }
    }

    public void launchMainMenu(Profile profile) throws SQLException {
        ApplicationController controller = new ApplicationController(this.primaryStage, profile);
        try {
            controller.show();
        } catch (FxmlNotFoundException e) {
            this.db.closeConnection();
            this.showErrorMessageAndExit("Unable to access the main menu.");
        }
    }

    /**
     * Show an error popup and exit the application.
     *
     * @param message The message to display in the popup.
     */
    private void showErrorMessageAndExit(String message) {
        Alert alert = new Alert(AlertType.ERROR);
        alert.setTitle("Error");
        alert.setHeaderText("An error has occurred");
        alert.setContentText(message);
        alert.showAndWait();
        Platform.exit();
    }

    private void startDb() throws SQLException, IOException {
        db = DatabaseManager.getInstance("jdbc:sqlite:db.sqlite");
        db.openConnection();
        db.initDB(getClass().getResourceAsStream("/sql/database.sql"));
    }
}
