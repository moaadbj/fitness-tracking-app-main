package ulb.controllers.Program;

import static ulb.views.FxmlStrings.PROGRAM_MENU_VIEW;

import java.sql.SQLException;
import java.util.List;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.stage.Modality;
import javafx.stage.Stage;
import ulb.controllers.Application.ApplicationController;
import ulb.controllers.GenericController;
import ulb.db.DatabaseManager;
import ulb.db.Program.ProgramDAO;
import ulb.exceptions.FxmlNotFoundException;
import ulb.models.Profile.Profile;
import ulb.models.Program.Program;
import ulb.views.Program.ProgramMenuViewController;

public class ProgramMenuController
    extends GenericController implements ProgramMenuViewController.ProgramMenuViewListener,
                                         ProgramCreationController.ProgramCreationListener {

    private final Profile profile;

    private ProgramMenuViewController viewController;

    private final ProgramDAO programDAO;

    public ProgramMenuController(Stage stage, Profile profile) {
        super();
        this.stage = stage;
        this.programDAO = DatabaseManager.getInstance().createProgramDAO();
        this.profile = profile;
    }

    /**
     * Add all programs in the database to the layout.
     */
    public void addToLayout() {
        try {
            final List<Program> programList = this.programDAO.getAll(this.profile.getId());
            for (Program program : programList) {
                this.addProgram(program);
            }
        } catch (SQLException e) {
            this.viewController.showError("Unable to retrieve the programs from the database.");
        }
    }

    /**
     * Add a program to the layout.
     *
     * @param program The program to add.
     */
    @Override
    public void addProgram(Program program) {
        ProgramItemController controllerIt = new ProgramItemController(this.programDAO, this);
        Stage tempStage;
        try {
            tempStage = controllerIt.createStage(program); // Create a new stage for a program.
            this.viewController.addProgramItem(tempStage); // add it to the layout.
        } catch (FxmlNotFoundException e) {
            this.viewController.showError("Could not create the stage for the new program.");
        }
    }

    @Override
    public int getProfileId() {
        return this.profile.getId();
    }

    @Override
    public void onPlusButtonClick(ActionEvent event) {
        Stage programCreationStage = new Stage();
        programCreationStage.initModality(Modality.APPLICATION_MODAL);
        programCreationStage.initOwner(stage);
        ProgramCreationController programCreationController =
            new ProgramCreationController(programCreationStage, this.programDAO, this);
        try {
            programCreationController.show();
        } catch (FxmlNotFoundException e) {
            this.viewController.showError("Unable to create a new exercise.");
        }
    }

    @Override
    public void backButtonClicked(ActionEvent event) {
        Stage stage = new Stage();
        ApplicationController appController = new ApplicationController(stage, this.profile);
        try {
            appController.show();
        } catch (FxmlNotFoundException e) {
            this.viewController.showError("Unable to return to the home page.");
        }
        this.stage.close();
    }

    @Override
    public void deleteProgram(Program program) throws SQLException {
        this.programDAO.delete(program.getId());
        this.refresh();
    }

    @Override
    public void refresh() {
        this.viewController.clearLayout();
        this.addToLayout();
    }

    @Override
    protected void setViewController(FXMLLoader loader) {
        this.viewController = loader.getController();
        this.viewController.setListener(this);
        this.addToLayout();
    }

    @Override
    protected String getFxmlPath() {
        return PROGRAM_MENU_VIEW.getFxmlString();
    }
}
