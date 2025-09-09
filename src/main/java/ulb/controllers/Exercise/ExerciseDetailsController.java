package ulb.controllers.Exercise;

import static ulb.views.FxmlStrings.EXERCISE_DETAILS_VIEW;

import javafx.fxml.FXMLLoader;
import javafx.stage.Stage;
import ulb.controllers.GenericController;
import ulb.models.Exercise.Exercise;
import ulb.views.Exercise.ExerciseDetailsViewController;

public class ExerciseDetailsController extends GenericController {
    private final Exercise exo;

    public ExerciseDetailsController(Stage stage, Exercise exo) {
        super();
        this.stage = stage;
        this.exo = exo;
    }

    @Override
    protected void setViewController(FXMLLoader loader) {
        ExerciseDetailsViewController viewController = loader.getController();
        viewController.setExercise(this.exo);
    }

    @Override
    protected String getFxmlPath() {
        return EXERCISE_DETAILS_VIEW.getFxmlString();
    }
}
