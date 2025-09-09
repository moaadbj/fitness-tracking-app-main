package ulb.controllers;

import java.io.IOException;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import ulb.exceptions.FxmlNotFoundException;

public abstract class GenericController {

    protected Stage stage;

    /**
     * Show the view controller
     *
     * @throws FxmlNotFoundException If the fxml file is not found throw an exception
     */
    public void show() throws FxmlNotFoundException {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(this.getFxmlPath()));
            loader.load();
            this.setViewController(loader);
            Parent root = loader.getRoot();
            this.stage.setScene(new Scene(root));
            this.stage.show();
        } catch (IOException | IllegalStateException e) {
            throw new FxmlNotFoundException("Could not load the FXML file for the view : " +
                                            this.getFxmlPath());
        }
    }

    protected abstract void setViewController(FXMLLoader loader);

    /**
     * Get the path to the fxml file
     *
     * @return The path to the fxml file
     */
    protected abstract String getFxmlPath();
}
