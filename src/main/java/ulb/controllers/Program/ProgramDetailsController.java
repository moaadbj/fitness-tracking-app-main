package ulb.controllers.Program;

import static ulb.views.FxmlStrings.PROGRAM_DETAILS_VIEW;

import javafx.fxml.FXMLLoader;
import javafx.stage.Stage;
import ulb.controllers.GenericController;
import ulb.models.Program.Program;
import ulb.views.Program.ProgramDetailsViewController;

public class ProgramDetailsController extends GenericController {

    private final Program program;

    public ProgramDetailsController(Stage stage, Program program) {
        this.stage = stage;
        this.program = program;
    }

    @Override
    protected void setViewController(FXMLLoader loader) {
        ProgramDetailsViewController viewController = loader.getController();
        viewController.setProgram(this.program);
    }

    @Override
    protected String getFxmlPath() {
        return PROGRAM_DETAILS_VIEW.getFxmlString();
    }
}
