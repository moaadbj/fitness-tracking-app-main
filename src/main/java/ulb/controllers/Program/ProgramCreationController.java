package ulb.controllers.Program;

import static ulb.views.FxmlStrings.PROGRAM_CREATION_VIEW;

import java.io.File;
import java.sql.SQLException;
import java.util.List;
import javafx.fxml.FXMLLoader;
import javafx.stage.Stage;
import ulb.controllers.GenericController;
import ulb.db.Program.ProgramDAO;
import ulb.exceptions.FxmlNotFoundException;
import ulb.models.Exercise.Exercise;
import ulb.models.Exercise.ExerciseProgram;
import ulb.models.Program.Program;
import ulb.views.Program.ProgramCreationViewController;

public class ProgramCreationController
    extends GenericController implements ProgramCreationViewController.ProgramCreationViewListener,
                                         ExerciseSelectionController.ExerciseSelectionListener {

    public interface ProgramCreationListener {

        void addProgram(Program program);
        int getProfileId();
        void refresh();
        void deleteProgram(Program program) throws SQLException;
    }

    private final ProgramCreationListener listener;

    private final ProgramDAO programDAO;

    private Program program;

    private ProgramCreationViewController viewController;

    private boolean isEdit = false;

    public ProgramCreationController(final Stage stage, final ProgramDAO programDAO,
                                     final ProgramCreationListener listener) {
        super();
        this.stage = stage;
        this.listener = listener;
        this.programDAO = programDAO;
    }

    public ProgramCreationController(final Stage stage, final ProgramDAO programDAO,
                                     final ProgramCreationListener listener,
                                     final Program program) {
        this(stage, programDAO, listener);
        this.program = program;
    }

    public void show(final Program program) throws FxmlNotFoundException {
        super.show();
        if (program != null) {
            this.viewController.setProgramInView(program);
            this.isEdit = true;
        }
    }

    @Override
    public void onPlusButtonClicked() {
        final Stage stage = new Stage();
        final ExerciseSelectionController exerciseSelectionController =
            new ExerciseSelectionController(stage, this);
        try {
            exerciseSelectionController.show();
        } catch (final FxmlNotFoundException e) {
            this.viewController.showError("Unable to add an exercise to the program.");
        }
    }

    @Override
    public void addExercise(final Exercise exercise, final int repetitions, final int pause,
                            final String unity) {
        final ExerciseProgram exProg = new ExerciseProgram(exercise, repetitions, pause, unity);
        this.viewController.addExerciseToTable(exProg);
    }

    @Override
    public void deleteExercise(final ExerciseProgram exercise) {
        try {
            this.programDAO.deleteExProgram(exercise, this.program.getId());
        } catch (final SQLException e) {
            this.viewController.showError("Unable to delete the exercise from the database.");
        }
    }

    @Override
    public void saveProgramClicked(final String programName, final int programDifficulty,
                                   final File image, final String description,
                                   final List<ExerciseProgram> exercises) {
        try {
            if (this.isEdit) {
                this.editProgram(programName, programDifficulty, image, description, exercises);
            } else {
                this.saveProgram(programName, programDifficulty, image, description, exercises);
            }
            this.listener.refresh();
            this.stage.close();
        } catch (final SQLException e) {
            this.viewController.showError("Unable to save the program.");
        }
    }

    @Override
    protected void setViewController(final FXMLLoader loader) {
        this.viewController = loader.getController();
        this.viewController.setListener(this);
    }

    @Override
    protected String getFxmlPath() {
        return PROGRAM_CREATION_VIEW.getFxmlString();
    }

    private void saveProgram(final String programName, final int programDifficulty,
                             final File image, final String description,
                             final List<ExerciseProgram> exercises) throws SQLException {
        this.program = new Program(programName, this.listener.getProfileId(), description,
                                   programDifficulty, exercises, image.getPath());
        this.programDAO.insert(this.program);
        this.listener.addProgram(this.program);
    }

    private void editProgram(final String programName, final int programDifficulty,
                             final File image, final String description,
                             final List<ExerciseProgram> exercises) throws SQLException {
        final Program newProgram =
            new Program(this.program.getId(), this.program.getProfileId(), programName, description,
                        programDifficulty, image.getPath());
        newProgram.setSeries(exercises);
        this.programDAO.update(newProgram);
        this.program = newProgram;
    }
}
