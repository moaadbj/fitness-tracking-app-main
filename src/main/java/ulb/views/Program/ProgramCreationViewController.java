package ulb.views.Program;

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
import ulb.models.Exercise.ExerciseProgram;
import ulb.models.Program.Program;
import ulb.views.GenericViewController;
import ulb.views.Program.ProgramCreationViewController.ProgramCreationViewListener;

public class ProgramCreationViewController
    extends GenericViewController<ProgramCreationViewListener> implements Initializable {

    public interface ProgramCreationViewListener {
        void onPlusButtonClicked();
        void saveProgramClicked(String programName, int programDifficulty, File image,
                                String description, List<ExerciseProgram> exercises)
            throws IOException, SQLException;

        void deleteExercise(ExerciseProgram deletedExercise);
    }

    @FXML private Slider difficultySlider;

    @FXML private TextField programName;

    @FXML private TextArea programDescription;

    @FXML private TableView<ExerciseProgram> tableExercises;

    @FXML private TableColumn<ExerciseProgram, String> exerciseName;

    @FXML private TableColumn<ExerciseProgram, Integer> quantity;

    @FXML private TableColumn<ExerciseProgram, Integer> restTime;

    @FXML private Label imagePath;

    @FXML private TableColumn<ExerciseProgram, String> reps;

    private File imageFile;

    private ObservableList<ExerciseProgram> exercisesPrograms;

    @Override
    public void initialize(URL location, ResourceBundle resources) {

        // make sure the property value factory should be exactly same as the e.g getStudentId from
        // your model class
        this.exerciseName.setCellValueFactory(new PropertyValueFactory<>("name"));
        this.quantity.setCellValueFactory(new PropertyValueFactory<>("repetition"));
        this.reps.setCellValueFactory(new PropertyValueFactory<>("unity"));
        this.restTime.setCellValueFactory(new PropertyValueFactory<>("pause"));
        this.exercisesPrograms = FXCollections.observableArrayList();
    }

    /**
     * Set all the properties of the program in the view.
     *
     * @param program The program to set in the view.
     */
    public void setProgramInView(Program program) {
        this.difficultySlider.setValue(program.getDifficulty());
        this.programDescription.setText(program.getDescription());
        this.programName.setText(program.getName());
        this.imageFile = new File(program.getImagePath());
        this.imagePath.setText(this.imageFile.getPath());
        for (ExerciseProgram exo : program.getSeries()) {
            this.addExerciseToTable(exo);
        }
    }

    public void addExerciseToTable(ExerciseProgram exProg) {
        this.exercisesPrograms.add(exProg);
        this.tableExercises.setItems(this.exercisesPrograms);
    }

    @FXML
    void saveProgram() {
        try {
            this.listener.saveProgramClicked(
                this.programName.getText(), (int)this.difficultySlider.getValue(), this.imageFile,
                this.programDescription.getText(), this.exercisesPrograms);
        } catch (NullPointerException e) {
            this.showError("Please import an image");
        } catch (IOException | SQLException | IllegalArgumentException e) {
            this.showError("Unable to save program in database.");
        }
    }

    @FXML
    void onPlusButtonClicked() {
        this.listener.onPlusButtonClicked();
    }

    @FXML
    void importImage() {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Select an image");
        this.imageFile = chooseImage();
        if (this.imageFile != null) {
            this.imagePath.setText(this.imageFile.getPath());
        }
    }

    @FXML
    void deleteExercise() {
        if (!this.tableExercises.getItems().isEmpty()) {
            ExerciseProgram deletedExercise =
                this.tableExercises.getSelectionModel().getSelectedItem();
            this.tableExercises.getItems().remove(deletedExercise);
            this.exercisesPrograms.remove(deletedExercise);
        }
    }

    private File chooseImage() {
        FileChooser chooser = new FileChooser();
        chooser.setTitle("Choose Image File");
        chooser.getExtensionFilters().add(
            new FileChooser.ExtensionFilter("Image Files", "*.jpeg", "*.jpg", "*.png"));
        return chooser.showOpenDialog(null);
    }
}
