package ulb.views.Profile;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import javafx.fxml.FXML;
import javafx.scene.control.Slider;
import javafx.scene.control.TextField;
import ulb.exceptions.BadTypeException;
import ulb.exceptions.EmptyFieldsException;
import ulb.models.Profile.Profile;
import ulb.views.GenericViewController;
import ulb.views.Profile.ProfileSignUpViewController.SignUpViewListener;

public class ProfileSignUpViewController extends GenericViewController<SignUpViewListener> {

    public interface SignUpViewListener {
        void signUp(String name, String password, String age, String weight, String height,
                    double pushUps, double sitUps, double pullUps)
            throws EmptyFieldsException, BadTypeException, SQLException;
    }

    @FXML private TextField ageField;

    @FXML private TextField heightField;

    @FXML private TextField nameField;

    @FXML private TextField passwordField;

    @FXML private Slider pullUpSlider;

    @FXML private Slider pushUpSlider;

    @FXML private Slider sitUpSlider;

    @FXML private TextField weightField;

    public void applyBorderStyle(List<TextField> textFields, String style) {
        for (TextField textField : textFields) {
            textField.getStyleClass().add(style);
        }
    }

    public void setProfileInView(Profile profile) {
        this.nameField.setText(profile.nickname());
        this.passwordField.setText(profile.getPassword());
        this.ageField.setText(String.valueOf(profile.age()));
        this.weightField.setText(String.valueOf(profile.weight()));
        this.heightField.setText(String.valueOf(profile.height()));
        this.pushUpSlider.setValue(profile.maxPushUps());
        this.sitUpSlider.setValue(profile.maxCrunches());
        this.pullUpSlider.setValue(profile.maxPullUps());
    }

    /**
     * This method is called when the user clicks the sign up button after filling
     * all the required fields.
     */
    @FXML
    void signUpClicked() {
        this.applyDefaultBorderStyle();
        try {
            this.checkAllFields();
            this.listener.signUp(this.nameField.getText(), this.passwordField.getText(),
                                 this.ageField.getText(), this.weightField.getText(),
                                 this.heightField.getText(), this.pushUpSlider.getValue(),
                                 this.sitUpSlider.getValue(), this.pullUpSlider.getValue());
        } catch (EmptyFieldsException e) {
            this.applyBorderStyle(e.getEmptyTextField(), "error");
        } catch (BadTypeException e) {
            this.applyBorderStyle(e.getBadTextField(), "error");
            this.showError("Please enter the correct values for each field");
        } catch (SQLException e) { this.showError("This user name already exists"); }
    }

    private void applyDefaultBorderStyle() {
        List<TextField> allTextFields = Arrays.asList(
            this.nameField, this.passwordField, this.ageField, this.heightField, this.weightField);
        for (TextField textField : allTextFields) {
            textField.getStyleClass().clear();
            textField.getStyleClass().addAll("text-field", "text-input");
        }
    }

    private List<TextField> checkType(TextField... fields) {
        List<TextField> badTextField = new ArrayList<>();
        for (TextField field : fields) {
            try {
                Integer.parseInt(field.getText());
            } catch (NumberFormatException e) { badTextField.add(field); }
        }
        return badTextField;
    }

    private List<TextField> checkFields(TextField... fields) {
        List<TextField> emptyTextField = new ArrayList<>();
        for (TextField field : fields) {
            if (field.getText() == null || field.getText().isEmpty()) {
                emptyTextField.add(field);
            }
        }
        return emptyTextField;
    }

    private void checkAllFields() throws BadTypeException, EmptyFieldsException {
        List<TextField> emptyTextField = this.checkFields(
            this.nameField, this.passwordField, this.ageField, this.weightField, this.heightField);
        List<TextField> badType = this.checkType(this.ageField, this.weightField, this.heightField);
        if (!emptyTextField.isEmpty())
            throw new EmptyFieldsException("Empty fields", emptyTextField);
        if (!badType.isEmpty())
            throw new BadTypeException("Bad type", badType);
    }
}
