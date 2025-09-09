package ulb.views.Program;

import java.io.*;
import java.io.File;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.DirectoryChooser;
import org.controlsfx.control.Rating;
import ulb.models.Exercise.ExerciseProgram;
import ulb.models.Program.Program;
import ulb.utils.pdf.PDFGenerator;
import ulb.utils.pdf.Program.GenerateProgramPDF;
import ulb.views.BaseGenericViewController;

public class ProgramDetailsViewController
    extends BaseGenericViewController implements Initializable {

    @FXML private TextArea descriptionProgram;

    @FXML private TableView<ExerciseProgram> exercisesTable;

    @FXML private TableColumn<ExerciseProgram, Integer> rest;

    @FXML private TableColumn<ExerciseProgram, Integer> reps;

    @FXML private TableColumn<ExerciseProgram, String> exerciseName;

    @FXML private Label programNameLabel;

    @FXML private Rating difficultyRating;

    @FXML private ImageView image;

    private Program program;

    /**
     * Set the program in the view in order to see all the details of it
     *
     * @param program the program to display
     */
    public void setProgram(final Program program) {
        this.program = program;
        this.descriptionProgram.setText(this.program.getDescription());
        this.exercisesTable.setItems(FXCollections.observableArrayList(this.program.getSeries()));
        this.programNameLabel.setText(this.program.getName());
        this.difficultyRating.setRating(this.program.getDifficulty());
        File file = new File(this.program.getImagePath());
        if (file.exists() && !file.isDirectory()) {
            this.image.setImage(new Image(file.toURI().toString()));
        }
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        this.exerciseName.setCellValueFactory(new PropertyValueFactory<>("name"));
        this.reps.setCellValueFactory(new PropertyValueFactory<>("repetition"));
        this.rest.setCellValueFactory(new PropertyValueFactory<>("pause"));
        this.difficultyRating.setMouseTransparent(true);
    }

    @FXML
    public void generatePDF() {
        try {
            DirectoryChooser directoryChooser = new DirectoryChooser();
            File selectedDirectory = directoryChooser.showDialog(null);
            if (selectedDirectory == null) {
                return;
            }
            String path = selectedDirectory.getPath() + "/" + this.program.getName() + ".pdf";
            PDFGenerator pdf = new GenerateProgramPDF(this.program, path);
            pdf.generatePdf();
        } catch (FileNotFoundException e) {
            this.showError("An error occurred during PDF creation.");
        }
    }
}
