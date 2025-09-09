package ulb.controllers.Exercise;

import static ulb.views.FxmlStrings.EXERCISE_ITEM_VIEW;

import java.sql.SQLException;
import javafx.fxml.FXMLLoader;
import javafx.stage.Stage;
import ulb.controllers.Exercise.ExerciseCreationController.ExerciseCreationListener;
import ulb.controllers.GenericItemController;
import ulb.exceptions.FxmlNotFoundException;
import ulb.models.Exercise.Exercise;
import ulb.views.Exercise.ExerciseItemViewController;

public class ExerciseItemController extends GenericItemController<Exercise>
    implements ExerciseItemViewController.ExerciseItemViewListener {

    public interface ExerciseItemListener {
        void deleteExercise(Exercise exo) throws SQLException;
    }

    private final ExerciseCreationListener exerciseCreationListener;

    private final ExerciseItemListener listener;

    private ExerciseItemViewController viewController;

    public ExerciseItemController(ExerciseCreationListener exerciseCreationListener,
                                  ExerciseItemListener listener) {
        this.exerciseCreationListener = exerciseCreationListener;
        this.listener = listener;
    }

    /**
     * Edit exercise's data.
     *
     * @param exo Exercise to edit
     */
    @Override
    public void onEditButtonClick(Exercise exo) throws SQLException {
        Stage stage = new Stage();
        ExerciseCreationController exerciseCreationController =
            new ExerciseCreationController(stage, exerciseCreationListener, exo);
        try {
            exerciseCreationController.show(exo);
        } catch (FxmlNotFoundException e) {
            this.viewController.showError("Unable to load FXML file for exercise creation view.");
        }
        stage.requestFocus();
    }

    /**
     * Event when the image of the exercise is clicked
     *
     * @param exo Exercise of which the image is clicked
     */
    @Override
    public void imageClicked(Exercise exo) throws FxmlNotFoundException {
        Stage stage = new Stage();
        ExerciseDetailsController exerciseDetailsController =
            new ExerciseDetailsController(stage, exo);
        try {
            exerciseDetailsController.show();
        } catch (FxmlNotFoundException e) {
            throw new FxmlNotFoundException("Unable to load exercise information.");
        }
    }

    /**
     * Delete an exercise from the database and from the view.
     *
     * @param exo Exercise to delete
     * @throws SQLException If there is an error with the database
     */
    @Override
    public void deleteExercise(Exercise exo) throws SQLException {
        this.listener.deleteExercise(exo);
    }

    @Override
    protected void setControllerProperties(FXMLLoader loader, Exercise item) {
        ExerciseItemViewController controller = loader.getController();
        controller.setListener(this);
        controller.setExo(item);
    }

    @Override
    protected String getFxmlPath() {
        return EXERCISE_ITEM_VIEW.getFxmlString();
    }
}
