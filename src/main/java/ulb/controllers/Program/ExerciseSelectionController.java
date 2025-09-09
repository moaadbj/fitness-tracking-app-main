package ulb.controllers.Program;

import static ulb.views.FxmlStrings.EXERCISE_SELECTION_VIEW;

import java.sql.SQLException;
import javafx.fxml.FXMLLoader;
import javafx.stage.Stage;
import ulb.controllers.GenericController;
import ulb.db.DatabaseManager;
import ulb.db.Exercise.ExerciseDAO;
import ulb.models.Exercise.Exercise;
import ulb.views.Program.ExerciseSelectionViewController;

public class ExerciseSelectionController extends GenericController
    implements ExerciseSelectionViewController.ExerciseSelectionViewListener {
    public interface ExerciseSelectionListener {
        void addExercise(Exercise exercise, int repetitions, int pause, String isChecked);
    }

    private final ExerciseSelectionListener listener;

    private ExerciseSelectionViewController viewController;

    private final ExerciseDAO exDAO;

    public ExerciseSelectionController(Stage stage, ExerciseSelectionListener listener) {
        this.listener = listener;
        this.stage = stage;
        this.exDAO = DatabaseManager.getInstance().createExerciseDAO();
    }

    @Override
    public void onAddButtonClicked(Exercise exercise, int repetitions, int pause,
                                   String isChecked) {
        this.listener.addExercise(exercise, repetitions, pause, isChecked);
        this.stage.close();
    }

    public void loadExercises() {
        try {
            this.viewController.loadExercises(this.exDAO.getAll());
        } catch (SQLException e) {
            this.viewController.showError("Unable to load the available exercises");
        }
    }

    @Override
    protected void setViewController(FXMLLoader loader) {
        this.viewController = loader.getController();
        this.viewController.setListener(this);
        this.loadExercises();
    }

    @Override
    protected String getFxmlPath() {
        return EXERCISE_SELECTION_VIEW.getFxmlString();
    }
}
