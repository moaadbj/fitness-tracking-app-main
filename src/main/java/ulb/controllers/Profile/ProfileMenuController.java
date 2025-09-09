package ulb.controllers.Profile;

import static ulb.views.FxmlStrings.PROFILE_MENU_VIEW;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javafx.fxml.FXMLLoader;
import javafx.stage.Modality;
import javafx.stage.Stage;
import ulb.controllers.GenericController;
import ulb.db.DatabaseManager;
import ulb.db.Profile.ProfileDAO;
import ulb.exceptions.FxmlNotFoundException;
import ulb.models.Profile.Profile;
import ulb.views.Profile.ProfileMenuViewController;

public class ProfileMenuController extends GenericController
    implements ProfileMenuViewController.ProfileMenuListener, LogInController.LogInChecker,
               SignUpController.SignUpListener {

    public interface LogInListenerChecker {
        Profile getProfile(String userName, String password) throws SQLException;

        void onCheckLogIn(String userName, String password) throws SQLException;
    }

    ProfileMenuViewController viewController;

    private final LogInListenerChecker listener;

    private Stage logInStage;
    private final ProfileDAO profileDAO;

    public ProfileMenuController(Stage primaryStage, LogInListenerChecker listener) {
        super();
        this.stage = primaryStage;
        this.listener = listener;
        this.profileDAO = DatabaseManager.getInstance().createProfileDAO();
    }

    @Override
    public void signUp(Profile profile) {
        this.viewController.addProfileVbox(profile.nickname());
    }

    public void hideLogInStage() { this.logInStage.close(); }

    /**
     * Show an error message when the password is incorrect.
     */
    public void badLogIn() { this.viewController.showError("Incorrect password"); }

    /**
     * Add a new profile.
     */
    @Override
    public void addNewProfile() {
        Stage signUpStage = new Stage();
        signUpStage.initModality(Modality.APPLICATION_MODAL);
        signUpStage.initOwner(stage);
        SignUpController signUpController = new SignUpController(signUpStage, this);
        try {
            signUpController.show();
        } catch (FxmlNotFoundException e) {
            this.viewController.showError("Unable to load the registration window");
        }
    }

    /**
     * Search for profiles.
     *
     * @return A list of profile names.
     */
    @Override
    public List<String> searchProfiles() {
        List<String> l = new ArrayList<>();
        try {
            List<Profile> profiles = this.profileDAO.getAll();
            for (Profile profile : profiles) {
                l.add(profile.nickname());
            }
        } catch (SQLException e) {
            this.viewController.showError("There was an error loading the profiles");
        }
        return l;
    }

    /**
     * Handle the event when a profile is selected.
     *
     * @param userName The username of the selected profile.
     */
    @Override
    public void profileSelectedClicked(String userName) {
        this.logInStage = new Stage();
        this.logInStage.initModality(Modality.APPLICATION_MODAL);
        this.logInStage.initOwner(stage);
        LogInController logInController = new LogInController(this.logInStage, this, userName);
        try {
            logInController.show();
        } catch (FxmlNotFoundException e) {
            this.viewController.showError("The login window could not be loaded");
        }
    }

    /**
     * @param userName The username of the profile to log in
     * @param password The password of the profile to log in
     */
    @Override
    public void checkLogIn(String userName, String password) throws SQLException {
        this.listener.onCheckLogIn(userName, password);
    }

    @Override
    protected void setViewController(FXMLLoader loader) {
        this.viewController = loader.getController();
        this.viewController.setListener(this);
        this.viewController.loadProfiles();
    }

    @Override
    protected String getFxmlPath() {
        return PROFILE_MENU_VIEW.getFxmlString();
    }
}
