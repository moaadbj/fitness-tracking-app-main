package ulb.controllers.Application;

import static ulb.views.FxmlStrings.APPLICATION_VIEW;

import java.sql.SQLException;
import javafx.application.Platform;
import javafx.fxml.FXMLLoader;
import javafx.stage.Modality;
import javafx.stage.Stage;
import ulb.controllers.Exercise.ExerciseMenuController;
import ulb.controllers.GenericController;
import ulb.controllers.Profile.SignUpController;
import ulb.controllers.Profile.SignUpController.SignUpListener;
import ulb.controllers.Program.ProgramMenuController;
import ulb.db.DatabaseManager;
import ulb.db.Profile.ProfileDAO;
import ulb.exceptions.FxmlNotFoundException;
import ulb.models.Profile.Profile;
import ulb.views.Application.ApplicationViewController;

public class ApplicationController
    extends GenericController implements ApplicationViewController.ApplicationViewListener,
                                         ExerciseMenuController.ExerciseListener {

    private Profile profile;

    private ApplicationViewController viewController;

    private SignUpListener editProfileListener;

    private final ProfileDAO profileDAO;

    public ApplicationController(Stage stage, Profile profile) {
        super();
        this.stage = stage;
        this.profile = profile;
        this.profileDAO = DatabaseManager.getInstance().createProfileDAO();
    }

    @Override // ExerciseListener
    public Profile getProfile() {
        return this.profile;
    }

    @Override // ApplicationViewListener
    public void accessExerciseWindow() {
        Stage stage = new Stage();
        ExerciseMenuController exerciseController = new ExerciseMenuController(stage, this);
        try {
            exerciseController.show();
        } catch (FxmlNotFoundException e) {
            this.viewController.showError("The application could not load the exercises.");
        }
        this.stage.close();
    }

    public void accessProgramsWindow() {
        Stage stage = new Stage();
        ProgramMenuController programMenuController =
            new ProgramMenuController(stage, this.profile);
        try {
            programMenuController.show();
        } catch (FxmlNotFoundException e) {
            this.viewController.showError("Unable to load the programs.");
        }
        this.stage.close();
    }

    @Override
    public void quitApplication() throws SQLException {
        DatabaseManager db = DatabaseManager.getInstance();
        db.closeConnection();
        Platform.exit();
    }

    /**
     * Show the edit profile window.
     */
    @Override // ApplicationViewListener
    public void showEditProfileWindow() {
        Stage editStage = new Stage();
        editStage.initModality(Modality.APPLICATION_MODAL);
        editStage.initOwner(stage);
        try {
            this.profile = this.profileDAO.get(this.profile.getId());
            SignUpController editProfileController =
                new SignUpController(editStage, this.editProfileListener, this.profile);
            editProfileController.show(this.profile);
        } catch (SQLException e) {
            this.viewController.showError("Unable to load the profile.");
        } catch (FxmlNotFoundException e) {
            this.viewController.showError("Unable to load the profile editing window.");
        }
    }

    @Override // GenericController
    protected String getFxmlPath() {
        return APPLICATION_VIEW.getFxmlString();
    }

    @Override
    protected void setViewController(FXMLLoader loader) {
        this.viewController = loader.getController();
        this.viewController.setListener(this);
    }
}
