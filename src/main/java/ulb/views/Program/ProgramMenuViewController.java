package ulb.views.Program;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import ulb.views.GenericViewController;
import ulb.views.Program.ProgramMenuViewController.ProgramMenuViewListener;

public class ProgramMenuViewController extends GenericViewController<ProgramMenuViewListener> {
    public interface ProgramMenuViewListener {
        void onPlusButtonClick(ActionEvent event);
        void backButtonClicked(ActionEvent event);
    }
    @FXML private VBox programLayout;

    public void addProgramItem(Stage programItem) {
        this.programLayout.getChildren().add(programItem.getScene().getRoot());
    }

    public void clearLayout() { this.programLayout.getChildren().clear(); }

    @FXML
    void onPlusButtonClick(ActionEvent event) {
        this.listener.onPlusButtonClick(event);
    }

    @FXML
    void backButtonClicked(ActionEvent event) {
        this.listener.backButtonClicked(event);
    }
}
