package ulb.views.Exercise;

import java.io.File;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import ulb.models.Exercise.Exercise;
import ulb.models.Muscle.Muscle;
import ulb.views.BaseGenericViewController;

public class ExerciseDetailsViewController extends BaseGenericViewController {

    @FXML private TextArea descripionDisplayer;

    @FXML private TextField difficultyDisplayer;

    @FXML private ImageView image;

    @FXML private TextField musclesDisplayer;

    @FXML private Label nameExo;

    private Exercise exo;

    public void setDescription() { descripionDisplayer.setText(this.exo.getDescription()); }

    public void setDifficulty() { difficultyDisplayer.setText(this.exo.getDifficulty() + ""); }

    public void setExercise(final Exercise exo) {
        this.exo = exo;
        this.setNameExo();
        this.setImage();
        this.setDifficulty();
        this.setMuscles();
        this.setDescription();
    }

    public void setImage() {
        String path = this.exo.getImagePath();
        if (this.exo.imagePathExists()) {
            if (this.exo.isResourcePath()) {
                this.image.setImage(new Image(getClass().getResourceAsStream(path)));
            } else {
                File file = new File(path);
                this.image.setImage(new Image(file.toURI().toString()));
            }
        }
    }

    public void setMuscles() {
        StringBuilder muscleContainer = new StringBuilder();
        for (final Muscle muscle : this.exo.getMuscles()) {
            muscleContainer.append(muscle.getName()).append(' ');
        }
        this.musclesDisplayer.setText(muscleContainer.toString());
    }

    public void setNameExo() { this.nameExo.setText(this.exo.getName()); }
}
