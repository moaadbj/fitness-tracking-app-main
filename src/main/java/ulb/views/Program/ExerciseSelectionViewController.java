package ulb.views.Program;

import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.ResourceBundle;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.text.Text;
import ulb.exceptions.EmptyFieldsException;
import ulb.models.Exercise.Exercise;
import ulb.views.GenericViewController;
import ulb.views.Program.ExerciseSelectionViewController.ExerciseSelectionViewListener;

public class ExerciseSelectionViewController
    extends GenericViewController<ExerciseSelectionViewListener> implements Initializable {

    public interface ExerciseSelectionViewListener {
        void onAddButtonClicked(Exercise exercise, int repetitions, int pause, String isChecked);
        void loadExercises();
    }

    @FXML private TextArea descriptionArea;

    @FXML private ComboBox<Exercise> exerciseComboBox;

    @FXML private TextField repetitionInput;

    @FXML private TextField pauseInput;

    @FXML private CheckBox timerCheckBox;

    @FXML private Text nbRepetition;

    @FXML private Text timerRepetition;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        this.exerciseComboBox.setItems(FXCollections.observableArrayList());
        this.repetitionInput.textProperty().addListener(
            (observable, oldValue,
             newValue) -> handleTextChange(this.repetitionInput, oldValue, newValue));

        this.pauseInput.textProperty().addListener(
            (observable, oldValue,
             newValue) -> handleTextChange(this.pauseInput, oldValue, newValue));
    }

    public Exercise getExercise() {
        return this.exerciseComboBox.getSelectionModel().getSelectedItem();
    }

    public int getRepetitions() { return Integer.parseInt(repetitionInput.getText()); }

    public int getPause() { return Integer.parseInt(pauseInput.getText()); }

    public boolean isChecked() { return timerCheckBox.isSelected(); }

    public void loadExercises(final List<Exercise> all) {
        this.exerciseComboBox.getItems().addAll(all);
    }

    /**
     * Apply a border style to all text Fields
     *
     * @param textFields list of text fields
     * @param style style to apply
     */
    public void applyBorderStyle(List<TextField> textFields, String style) {
        for (TextField textField : textFields) {
            textField.getStyleClass().add(style);
        }
    }

    @FXML
    public void useTimer() {
        timerCheckBox.isSelected();
        if (this.nbRepetition.isVisible()) {
            this.nbRepetition.setVisible(false);
            this.timerRepetition.setVisible(true);
        } else {
            this.nbRepetition.setVisible(true);
            this.timerRepetition.setVisible(false);
        }
    }

    @FXML
    void onAddButtonClicked() {
        this.addDefaultBorderStyle();
        try {
            this.checkAllFields();
            this.listener.onAddButtonClicked(this.getExercise(), this.getRepetitions(),
                                             this.getPause(), this.isChecked() ? "secs" : "reps");
        } catch (EmptyFieldsException e) {
            this.applyBorderStyle(e.getEmptyTextField(), "error");
            this.showError("Please fill in all fields");
        }
    }

    @FXML
    void select() {
        Exercise selected = this.exerciseComboBox.getSelectionModel().getSelectedItem();
        this.descriptionArea.setText(selected.getDescription());
        this.timerCheckBox.setSelected(!selected.getCanUseReps());
        this.timerCheckBox.setDisable(!selected.getCanUseReps());
        if (!selected.getCanUseReps()) {
            this.useTimer();
        } else {
            this.nbRepetition.setVisible(true);
            this.timerRepetition.setVisible(false);
        }
    }

    /**
     * Check if all the necessary fields are filled
     *
     * @throws EmptyFieldsException If one or more fields are empty
     */
    private void checkAllFields() throws EmptyFieldsException {
        List<TextField> textFields = Arrays.asList(this.repetitionInput, this.pauseInput);
        List<TextField> emptyTextField = new ArrayList<>();
        for (TextField textField : textFields) {
            if (textField.getText().isEmpty()) {
                emptyTextField.add(textField);
            }
        }

        if (this.exerciseComboBox.getSelectionModel().isEmpty() ||
            this.repetitionInput.getText().isEmpty() || this.pauseInput.getText().isEmpty()) {
            throw new EmptyFieldsException("Empty fields", emptyTextField);
        }
    }

    private void addDefaultBorderStyle() {
        List<TextField> allTextFields = Arrays.asList(this.repetitionInput, this.pauseInput);
        for (TextField textField : allTextFields) {
            textField.getStyleClass().clear();
            textField.getStyleClass().addAll("text-field", "text-input");
        }
    }

    private void handleTextChange(TextField textField, String oldValue, String newValue) {

        if (!newValue.matches("\\d*")) {
            textField.setText(oldValue);
        }
    }
}
