package ulb.views.Exercise;

import java.io.IOException;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import ulb.views.Exercise.ExerciseMenuViewController.ExerciseViewListener;
import ulb.views.GenericViewController;

public class ExerciseMenuViewController extends GenericViewController<ExerciseViewListener> {

    public interface ExerciseViewListener {
        void onPlusButtonClick();
        void backButtonClicked(ActionEvent event) throws IOException;
    }

    @FXML private VBox exerciseLayout;

    public void backButtonClicked(ActionEvent event) throws IOException {
        this.listener.backButtonClicked(event);
    }

    public void clearLayout() { this.exerciseLayout.getChildren().clear(); }

    public void addStage(Stage stage) {
        this.exerciseLayout.getChildren().add(stage.getScene().getRoot());
    }

    @FXML
    void onPlusButtonClick() {
        this.listener.onPlusButtonClick();
    }
}
