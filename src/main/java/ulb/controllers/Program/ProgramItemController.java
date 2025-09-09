package ulb.controllers.Program;

import static ulb.views.FxmlStrings.PROGRAM_ITEM_VIEW;

import java.sql.SQLException;
import javafx.fxml.FXMLLoader;
import javafx.stage.Stage;
import ulb.controllers.GenericItemController;
import ulb.controllers.Program.ProgramCreationController.ProgramCreationListener;
import ulb.controllers.WorkoutSession.WorkoutSessionController;
import ulb.db.Program.ProgramDAO;
import ulb.exceptions.FxmlNotFoundException;
import ulb.models.Program.Program;
import ulb.views.Program.ProgramItemViewController;

public class ProgramItemController extends GenericItemController<Program>
    implements ProgramItemViewController.ProgramItemViewListener {

    private final ProgramCreationListener programCreationListener;

    private ProgramItemViewController viewController;

    private final ProgramDAO programDAO;

    public ProgramItemController(ProgramDAO programDAO, ProgramCreationListener listener) {
        this.programCreationListener = listener;
        this.programDAO = programDAO;
    }

    /**
     * Edit program datas
     *
     * @param program the program to edit
     */
    @Override
    public void onEditButtonClick(Program program) {
        Stage stage = new Stage();
        ProgramCreationController programCreationController = new ProgramCreationController(
            stage, this.programDAO, this.programCreationListener, program);
        try {
            programCreationController.show(program);
        } catch (FxmlNotFoundException e) {
            this.viewController.showError(
                "Unable to load the FXML file for the exercise creation view.");
        }
        stage.requestFocus();
    }

    @Override
    public void onGoButtonClick(Program program) {
        Stage stage = new Stage();
        try {
            WorkoutSessionController workoutSessionController =
                new WorkoutSessionController(stage, program);
            workoutSessionController.show();
        } catch (FxmlNotFoundException e) {
            this.viewController.showError("Unable to start the training session");
        } catch (IllegalArgumentException e) {
            this.viewController.showError("Unable to start a program without exercises");
        }
        stage.requestFocus();
    }

    @Override
    public void onDeleteButtonClick(Program program) throws SQLException {
        this.programCreationListener.deleteProgram(program);
    }

    /**
     * Open a detailed view of the program when the image is clicked
     *
     * @param program Program of which the details are to be shown
     */
    @Override
    public void imageClicked(Program program) throws FxmlNotFoundException {
        Stage stage = new Stage();
        ProgramDetailsController programDetailsController =
            new ProgramDetailsController(stage, program);
        try {
            programDetailsController.show();
        } catch (FxmlNotFoundException e) {
            throw new FxmlNotFoundException("Unable to display the program details");
        }
    }

    @Override
    protected void setControllerProperties(FXMLLoader loader, Program item) {
        this.viewController = loader.getController();
        this.viewController.setListener(this);
        this.viewController.setProgram(item);
    }

    @Override
    protected String getFxmlPath() {
        return PROGRAM_ITEM_VIEW.getFxmlString();
    }
}
