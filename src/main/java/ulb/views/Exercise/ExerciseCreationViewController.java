package ulb.views.Exercise;

import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.sql.SQLException;
import java.util.List;
import java.util.ResourceBundle;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.FileChooser;
import org.controlsfx.control.textfield.TextFields;
import ulb.models.Exercise.Exercise;
import ulb.models.Muscle.Muscle;
import ulb.views.Exercise.ExerciseCreationViewController.ExerciseCreationViewListener;
import ulb.views.GenericViewController;

public class ExerciseCreationViewController
    extends GenericViewController<ExerciseCreationViewListener> implements Initializable {

    public interface ExerciseCreationViewListener {
        void saveExerciseClicked(String exName, String exerciseDescriptionText, String imageFile,
                                 int exDifficulty, List<Muscle> muscles, boolean canUseReps)
            throws IOException, SQLException;

        List<String> getMusclesNames() throws SQLException;

        List<Muscle> getAllMuscles() throws SQLException;
    }

    @FXML private Label imagePathLabel;

    @FXML private Slider difficultySlider;

    @FXML private TextArea exerciseDescription;

    @FXML private TextField exerciseName;

    @FXML private TextField muscleName;

    @FXML private TableView<Muscle> tableMuscle;

    @FXML private TableColumn<Muscle, String> muscleColumn;

    @FXML private CheckBox repetitionCheckBox;

    private File imageFile;

    private ObservableList<Muscle> selectedMuscle;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        this.muscleColumn.setCellValueFactory(new PropertyValueFactory<>("name"));
        this.selectedMuscle = FXCollections.observableArrayList();
    }

    /**
     * Set all the properties of the exercise in the view.
     *
     * @param exo The exercise to set in the view.
     */
    public void setExerciseInView(Exercise exo) throws SQLException {
        this.difficultySlider.setValue(exo.getDifficulty());
        this.exerciseDescription.setText(exo.getDescription());
        this.exerciseName.setText(exo.getName());
        this.imageFile = new File(exo.getImagePath());
        this.imagePathLabel.setText(this.imageFile.getPath());
        List<Muscle> muscleList = getMusclesFromController();
        for (Muscle tmp : muscleList) {
            for (Muscle exoMuscle : exo.getMuscles()) {
                if (tmp.equals(exoMuscle)) {
                    this.addMuscleToTable(tmp);
                }
            }
        }
        this.repetitionCheckBox.setSelected(exo.getCanUseReps());
    }

    public void addMuscleToTable(Muscle muscle) {
        this.selectedMuscle.add(muscle);
        this.tableMuscle.setItems(this.selectedMuscle);
    }

    public List<String> getMusclesNamesFromController() throws SQLException {
        return this.listener.getMusclesNames();
    }

    public List<Muscle> getMusclesFromController() throws SQLException {
        return this.listener.getAllMuscles();
    }

    public void setAutocompletion() {
        try {
            List<String> musclesList = getMusclesNamesFromController();
            TextFields.bindAutoCompletion(muscleName, musclesList);
        } catch (SQLException e) { this.showError("Unable to retrieve muscle names."); }
    }

    /** This method let the user add a muscle to the exercise he's creating */
    @FXML
    public void addMusclesButton() throws SQLException {
        List<Muscle> musclesList = getMusclesFromController();
        for (Muscle muscle : musclesList) {
            if (muscle.equals(this.muscleName.getText()) && !alreadyChosen()) {
                this.selectedMuscle.add(muscle);
                this.tableMuscle.setItems(this.selectedMuscle);
            }
        }
        this.muscleName.setText(""); // reset the search bar
    }

    @FXML
    public void deleteMuscle() throws SQLException {
        if (this.tableMuscle.getItems().isEmpty()) {
            return;
        }
        List<Muscle> musclesList = getMusclesFromController();
        for (Muscle muscle : musclesList) {
            Muscle tmp = this.tableMuscle.getSelectionModel().getSelectedItem();
            if (tmp.equals(muscle)) {
                this.tableMuscle.getItems().remove(tmp);
                this.selectedMuscle.remove(tmp);
                return;
            }
        }
    }

    @FXML
    void importExerciseImageClicked() {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Select an image");
        fileChooser.getExtensionFilters().add(
            new FileChooser.ExtensionFilter("Image Files", "*.jpeg", "*.jpg", "*.png"));
        this.imageFile = chooseImage();
        if (this.imageFile != null) {
            this.imagePathLabel.setText(this.imageFile.getPath());
        }
    }

    /** Saves the exercise to the database. */
    @FXML
    void saveExerciseClicked() {
        try {
            this.listener.saveExerciseClicked(
                this.exerciseName.getText(), this.exerciseDescription.getText(),
                this.imageFile.getPath(), (int)this.difficultySlider.getValue(),
                this.selectedMuscle, this.repetitionCheckBox.isSelected());
        } catch (NullPointerException e) {
            this.showError("Please import an image.");
        } catch (IOException | SQLException | IllegalArgumentException e) {
            this.showError("Unable to save exercise in database.");
        }
    }

    @FXML
    void toggleRepetitions() {
        if (this.repetitionCheckBox.isSelected()) {
            this.repetitionCheckBox.setSelected(true);
        } else {
            this.repetitionCheckBox.setSelected(false);
        }
    }

    private File chooseImage() {
        FileChooser chooser = new FileChooser();
        chooser.setTitle("Choose Image File");
        chooser.getExtensionFilters().add(
            new FileChooser.ExtensionFilter("Image Files", "*.jpeg", "*.jpg", "*.png"));
        return chooser.showOpenDialog(null);
    }

    /**
     * This method check if a muscle has already been chosen by the user or not
     *
     * @return true or false whether the user has already selected the muscle
     */
    private boolean alreadyChosen() {
        for (Muscle muscle : this.selectedMuscle) {
            if (muscle.equals(muscleName.getText())) {
                return true;
            }
        }
        return false;
    }
}
