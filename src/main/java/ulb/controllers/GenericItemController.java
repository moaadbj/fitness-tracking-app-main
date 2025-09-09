package ulb.controllers;

import java.io.IOException;
import java.sql.SQLException;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import ulb.exceptions.FxmlNotFoundException;

public abstract class GenericItemController<T> {

    public Stage createStage(T item) throws FxmlNotFoundException {
        try {
            Stage stage;
            FXMLLoader loader = new FXMLLoader(getClass().getResource(getFxmlPath()));
            Parent temp = loader.load();
            setControllerProperties(loader, item);
            stage = new Stage();
            stage.setScene(new Scene(temp));
            return stage;
        } catch (IOException e) {
            throw new FxmlNotFoundException("Could not load the FXML file for the view : " +
                                            getFxmlPath());
        }
    }

    protected abstract void setControllerProperties(FXMLLoader loader, T item) throws IOException;
    protected abstract String getFxmlPath();
    protected abstract void onEditButtonClick(T item) throws SQLException;
    protected abstract void imageClicked(T item) throws FxmlNotFoundException;
}
