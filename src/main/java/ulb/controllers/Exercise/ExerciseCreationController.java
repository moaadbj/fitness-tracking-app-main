package ulb.controllers.Exercise;

import static ulb.views.FxmlStrings.EXERCISE_CREATION_VIEW;

import java.sql.SQLException;
import java.util.List;
import javafx.fxml.FXMLLoader;
import javafx.stage.Stage;
import ulb.controllers.GenericController;
import ulb.db.DatabaseManager;
import ulb.db.Exercise.ExerciseDAO;
import ulb.db.Muscle.MuscleDAO;
import ulb.exceptions.FxmlNotFoundException;
import ulb.models.Exercise.Exercise;
import ulb.models.Muscle.Muscle;
import ulb.views.Exercise.ExerciseCreationViewController;

public class ExerciseCreationController extends GenericController
    implements ExerciseCreationViewController.ExerciseCreationViewListener {

    public interface ExerciseCreationListener {
        void addExercise(Exercise exercise);
        void refresh() throws SQLException;
    }

    private boolean isEdit = false;

    private final ExerciseCreationListener listener;

    private final ExerciseDAO exDAO;

    private Exercise exercise;

    private ExerciseCreationViewController viewController;

    public ExerciseCreationController(final Stage stage, final ExerciseCreationListener listener) {
        super();
        this.stage = stage;
        this.listener = listener;
        this.exDAO = DatabaseManager.getInstance().createExerciseDAO();
    }

    public ExerciseCreationController(final Stage stage, final ExerciseCreationListener listener,
                                      final Exercise exo) {
        this(stage, listener);
        this.exercise = exo;
    }

    public void show(final Exercise exo) throws FxmlNotFoundException, SQLException {
        this.show();
        if (exo != null) { // there's already an exercise so the user is trying to edit it
            this.viewController.setExerciseInView(exo);
            this.isEdit = true;
        }
    }

    /**
     * Creates a new exercise and saves it to the database.
     *
     * @param exName The name of the exercise.
     * @param exerciseDescriptionText The description of the exercise.
     * @param imagePath The image of the exercise.
     * @param exDifficulty Difficult level of the exercise.
     * @param muscles List of muscles used in the exercise.
     */
    @Override
    public void saveExerciseClicked(final String exName, final String exerciseDescriptionText,
                                    final String imagePath, final int exDifficulty,
                                    final List<Muscle> muscles, boolean canUseReps) {
        try {
            if (this.isEdit) {
                this.editExercise(exName, exerciseDescriptionText, imagePath, exDifficulty, muscles,
                                  canUseReps);
            } else {
                this.saveExercise(exName, exerciseDescriptionText, imagePath, exDifficulty, muscles,
                                  canUseReps);
            }
            this.listener.refresh();
            this.stage.close();
        } catch (final SQLException e) {
            this.viewController.showError("Unable to add exercise to database.");
        }
    }

    @Override
    public List<Muscle> getAllMuscles() throws SQLException {
        final MuscleDAO muscleDAO = DatabaseManager.getInstance().createMuscleDAO();
        return muscleDAO.getAll();
    }

    @Override
    public List<String> getMusclesNames() throws SQLException {
        final MuscleDAO muscleDAO = DatabaseManager.getInstance().createMuscleDAO();
        return muscleDAO.getAllMusclesNames();
    }

    @Override
    protected void setViewController(final FXMLLoader loader) {
        this.viewController = loader.getController();
        this.viewController.setListener(this);
        this.viewController.setAutocompletion();
    }

    @Override
    protected String getFxmlPath() {
        return EXERCISE_CREATION_VIEW.getFxmlString();
    }

    private void saveExercise(final String exName, final String exerciseDescriptionText,
                              final String imagePath, final int exDifficulty,
                              final List<Muscle> muscles, boolean canUseReps) throws SQLException {
        this.exercise = new Exercise(exName, exerciseDescriptionText, imagePath, exDifficulty,
                                     muscles, canUseReps);
        final int newId = this.exDAO.insert(this.exercise);
        this.exercise.setId(newId);
        this.listener.addExercise(this.exercise);
    }

    private void editExercise(final String exName, final String exerciseDescriptionText,
                              final String imagePath, final int exDifficulty,
                              final List<Muscle> muscles, boolean canUseReps) throws SQLException {
        final Exercise newExo = new Exercise(this.exercise.getId(), exName, exerciseDescriptionText,
                                             imagePath, exDifficulty, muscles, canUseReps);
        this.exDAO.update(newExo);
        this.exercise = newExo;
    }
}
