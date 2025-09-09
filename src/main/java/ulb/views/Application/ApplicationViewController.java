package ulb.views.Application;

import java.sql.SQLException;
import javafx.fxml.FXML;
import ulb.views.Application.ApplicationViewController.ApplicationViewListener;
import ulb.views.GenericViewController;

public class ApplicationViewController extends GenericViewController<ApplicationViewListener> {

    public interface ApplicationViewListener {
        void accessExerciseWindow() throws SQLException;
        void quitApplication() throws SQLException;
        void accessProgramsWindow();
        void showEditProfileWindow();
    }

    public void exercisesAccessClicked() throws SQLException {
        this.listener.accessExerciseWindow();
    }

    public void quitButtonClicked() throws SQLException { this.listener.quitApplication(); }

    public void programsAccessClicked() { this.listener.accessProgramsWindow(); }

    @FXML
    void editButtonClicked() {
        this.listener.showEditProfileWindow();
    }
}
