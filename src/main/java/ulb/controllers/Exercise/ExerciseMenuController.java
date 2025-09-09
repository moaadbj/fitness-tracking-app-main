package ulb.controllers.Exercise;

import static ulb.views.FxmlStrings.EXERCISE_MENU_VIEW;

import java.sql.SQLException;
import java.util.List;
import javafx.fxml.FXMLLoader;
import javafx.stage.Stage;
import ulb.controllers.Application.ApplicationController;
import ulb.controllers.GenericController;
import ulb.db.DatabaseManager;
import ulb.db.Exercise.ExerciseDAO;
import ulb.exceptions.FxmlNotFoundException;
import ulb.models.Exercise.Exercise;
import ulb.models.Profile.Profile;
import ulb.views.Exercise.ExerciseMenuViewController;

public class ExerciseMenuController
    extends GenericController implements ExerciseMenuViewController.ExerciseViewListener,
                                         ExerciseCreationController.ExerciseCreationListener,
                                         ExerciseItemController.ExerciseItemListener {

    public interface ExerciseListener {
        Profile getProfile();
    }
    private final ExerciseListener listener;
    private ExerciseMenuViewController viewController;
    private final ExerciseDAO exDao;

    public ExerciseMenuController(Stage stage, ExerciseListener listener) {
        super();
        this.stage = stage;
        this.listener = listener;
        this.exDao = DatabaseManager.getInstance().createExerciseDAO();
    }

    /**
     * Delete an exercise from the database and from the view.
     *
     * @param exo Exercise we want to delete.
     * @throws SQLException Thrown if there is an error with the database.
     */
    @Override
    public void deleteExercise(Exercise exo) throws SQLException {
        this.exDao.delete(exo.getId());
        this.refresh();
    }

    /** Add all exercises in the database to the layout. */
    public void addToLayout() {
        try {
            final List<Exercise> exerciseL = this.exDao.getAll();
            for (Exercise ex : exerciseL) {
                this.addExercise(ex);
            }
        } catch (SQLException e) {
            this.viewController.showError("Unable to get all exercises from the database.");
        }
    }

    /**
     * Add an exercise to the layout.
     *
     * @param ex The exercise to add.
     */
    @Override
    public void addExercise(Exercise ex) {
        ExerciseItemController controllerIt = new ExerciseItemController(this, this);
        Stage tempStage;
        try {
            tempStage = controllerIt.createStage(ex); // Create a new stage for one exercise.
            this.viewController.addStage(tempStage);  // add it to the layout.
        } catch (FxmlNotFoundException e) {
            this.viewController.showError("Unable to create a new exercise in the view.");
        }
    }

    /**
     * Create a new stage for the creation of a new exercise.
     */
    @Override
    public void onPlusButtonClick() {
        Stage stage = new Stage();
        ExerciseCreationController exerciseCreationController =
            new ExerciseCreationController(stage, this);
        try {
            exerciseCreationController.show();
        } catch (FxmlNotFoundException e) {
            this.viewController.showError(
                "An error occurred during the creation of the exercise creation view.");
        }
        stage.requestFocus();
    }

    /**
     * Clears the layout containing all the exercises and add them again in order to update
     * the new modified exercises of the database.
     */
    @Override
    public void refresh() {
        this.viewController.clearLayout();
        this.addToLayout();
    }

    /**
     * Go back to home page.
     *
     * @param event The event that triggered the method.
     */
    @Override
    public void backButtonClicked(javafx.event.ActionEvent event) {
        Stage stage = new Stage();
        ApplicationController appController =
            new ApplicationController(stage, this.listener.getProfile());
        try {
            appController.show();
            this.stage.close();
        } catch (FxmlNotFoundException e) {
            this.viewController.showError("Unable to return to the home page.");
        }
    }

    public ExerciseMenuViewController getViewController() { return this.viewController; }

    @Override
    protected void setViewController(FXMLLoader loader) {
        this.viewController = loader.getController();
        this.viewController.setListener(this);
        this.addToLayout();
    }

    @Override
    protected String getFxmlPath() {
        return EXERCISE_MENU_VIEW.getFxmlString();
    }
}
