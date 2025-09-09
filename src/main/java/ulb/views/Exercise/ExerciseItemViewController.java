package ulb.views.Exercise;

import java.io.File;
import java.net.URL;
import java.sql.SQLException;
import java.util.Optional;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.text.Text;
import ulb.exceptions.FxmlNotFoundException;
import ulb.models.Exercise.Exercise;
import ulb.views.Exercise.ExerciseItemViewController.ExerciseItemViewListener;
import ulb.views.GenericViewController;

public class ExerciseItemViewController
    extends GenericViewController<ExerciseItemViewListener> implements Initializable {

    public interface ExerciseItemViewListener {
        void onEditButtonClick(Exercise exo) throws SQLException;
        void imageClicked(Exercise exo) throws FxmlNotFoundException;
        void deleteExercise(Exercise exo) throws SQLException;
    }
    @FXML private Button deleteButton;

    @FXML private Text difficulty;

    @FXML private ImageView icon;

    @FXML private Label name;

    @FXML private Button editButton;

    private Exercise exo;

    @FXML
    public void onEditButtonClick() throws SQLException {
        this.listener.onEditButtonClick(this.exo);
    }

    public void setExo(Exercise exo) {
        this.exo = exo;
        this.setImage();
        this.setName();
        this.setDifficulty();
    }

    public void setName() { this.name.setText(this.exo.getName()); }

    public void setDifficulty() { this.difficulty.setText(this.exo.getDifficulty() + ""); }

    @Override
    public void initialize(URL arg0, ResourceBundle arg1) {
        // Add a png to the icon
        Image imProfile = new Image(getClass().getResourceAsStream("/img/image-icon.png"));
        this.icon.setImage(imProfile);
        Image imgEdit = new Image(getClass().getResourceAsStream("/img/edit-icon.png"));
        Image imgDelete = new Image(getClass().getResourceAsStream("/img/delete-icon.png"));
        this.setButtonIcons(imgEdit, this.editButton);
        this.setButtonIcons(imgDelete, this.deleteButton);
    }

    /**
     * Event when the image of the exercise is clicked
     *
     */
    public void imageClicked() {
        try {
            this.listener.imageClicked(this.exo);
        } catch (FxmlNotFoundException e) { this.showError("Unable to load exercise details"); }
    }

    @FXML
    void onDeleteButtonClick() throws SQLException {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Delete exercise");
        alert.setHeaderText("This action is irreversible!");
        alert.setContentText("Are you sure you want to delete this exercise?");
        Optional<ButtonType> res = alert.showAndWait();
        if (res.get() == ButtonType.OK) {
            this.listener.deleteExercise(this.exo);
        } else {
            alert.close();
        }
    }

    private void setImage() {
        String path = this.exo.getImagePath();
        if (this.exo.imagePathExists()) {
            if (this.exo.isResourcePath()) {
                this.icon.setImage(new Image(getClass().getResourceAsStream(path)));
            } else {
                File file = new File(path);
                this.icon.setImage(new Image(file.toURI().toString()));
            }
        }
    }
}
