package ulb.views.Program;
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
import ulb.models.Program.Program;
import ulb.views.GenericViewController;
import ulb.views.Program.ProgramItemViewController.ProgramItemViewListener;

public class ProgramItemViewController
    extends GenericViewController<ProgramItemViewListener> implements Initializable {

    public interface ProgramItemViewListener {
        void onEditButtonClick(Program program);

        void onGoButtonClick(Program program);

        void onDeleteButtonClick(Program program) throws SQLException;

        void imageClicked(Program program) throws FxmlNotFoundException;
    }

    @FXML private Text difficulty;

    @FXML private ImageView icon;

    @FXML private Label name;

    @FXML private Button editButton;

    @FXML private Button deleteButton;

    @FXML private Button goButton;

    private Program program;

    public void setProgram(Program program) {
        this.program = program;
        String path = this.program.getImagePath();
        File file = new File(path);
        if (file.exists() && !file.isDirectory()) {
            this.icon.setImage(new Image(file.toURI().toString()));
        }
        this.name.setText(this.program.getName());
        this.difficulty.setText(String.valueOf(this.program.getDifficulty()));
    }

    @Override
    public void initialize(URL url, ResourceBundle arg) {
        // Add a png to the icon
        Image imProfile = new Image(getClass().getResourceAsStream("/img/image-icon.png"));
        Image imgEdit = new Image(getClass().getResourceAsStream("/img/edit-icon.png"));
        Image imgGo = new Image(getClass().getResourceAsStream("/img/go-icon.png"));
        Image imgDelete = new Image(getClass().getResourceAsStream("/img/delete-icon.png"));
        this.icon.setImage(imProfile);
        this.setButtonIcons(imgGo, this.goButton);
        this.setButtonIcons(imgEdit, this.editButton);
        this.setButtonIcons(imgDelete, this.deleteButton);
    }

    @FXML
    public void onEditButtonClick() {
        this.listener.onEditButtonClick(this.program);
    }

    @FXML
    public void onGoButtonClick() {
        this.listener.onGoButtonClick(this.program);
    }

    @FXML
    public void onDeleteButtonClick() throws SQLException {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Delete Program");
        alert.setHeaderText("This action is irreversible!");
        alert.setContentText("Are you sure you want to delete this program?");
        Optional<ButtonType> res = alert.showAndWait();
        if (res.get() == ButtonType.OK)
            this.listener.onDeleteButtonClick(this.program);
        else {
            alert.close();
        }
    }

    /** Event when the image of the exercise is clicked */
    @FXML
    void imageClicked() {
        try {
            this.listener.imageClicked(this.program);
        } catch (FxmlNotFoundException e) { this.showError("Unable to load program details."); }
    }
}
