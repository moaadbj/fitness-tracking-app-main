package ulb.views.Profile;

import java.io.IOException;
import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.ScrollPane.ScrollBarPolicy;
import javafx.scene.layout.VBox;
import ulb.views.GenericViewController;
import ulb.views.Profile.ProfileMenuViewController.ProfileMenuListener;

public class ProfileMenuViewController
    extends GenericViewController<ProfileMenuListener> implements Initializable {

    public interface ProfileMenuListener {
        void addNewProfile();
        List<String> searchProfiles();

        void profileSelectedClicked(String userName) throws IOException;
    }

    @FXML private ScrollPane paneProfileSelection;

    VBox vboxProfileSelection;

    /**
     * Load the profiles from the database and display them in the scroll pane.
     */
    public void loadProfiles() {
        final List<String> profiles =
            this.listener.searchProfiles(); // get the profiles from the database
        for (final String profile : profiles) {
            this.addProfileVbox(profile);
        }
    }

    public void addProfileVbox(String profile) {
        final Button b = new Button(profile);
        b.setFont(javafx.scene.text.Font.font("System", 24));
        b.setOnAction(e -> {
            try {
                profileSelectedClicked(profile);
            } catch (final IOException ex) { throw new RuntimeException(ex); }
        });
        this.vboxProfileSelection.getChildren().add(b);
    }

    @Override
    public void initialize(final URL arg0, final ResourceBundle arg1) {
        this.vboxProfileSelection = new VBox(10); // spacing between buttons inside VBox
        this.setVboxSettings();
        // make the scroll pane bg transparent
        this.paneProfileSelection.setStyle("-fx-background-color:transparent;");
        // Hide the horizontal scroll bar
        this.paneProfileSelection.setHbarPolicy(ScrollBarPolicy.NEVER);
        this.paneProfileSelection.setContent(vboxProfileSelection);
    }

    /**
     * Event handler for the add new profile button when the user wants to add a new profile.
     */
    @FXML
    void addNewProfile() {
        this.listener.addNewProfile();
    }

    /**
     * Event handler for when the user selects a profile and click to log in.
     * @param userName The name of the profile that the user selected.
     * @throws IOException If the profile cannot be selected.
     */
    void profileSelectedClicked(final String userName) throws IOException {
        this.listener.profileSelectedClicked(userName);
    }

    /**
     * Set the settings for the VBox that will contain the profiles buttons.
     */
    private void setVboxSettings() {
        this.vboxProfileSelection.setPrefWidth(this.paneProfileSelection.getPrefWidth());
        this.vboxProfileSelection.setAlignment(Pos.BASELINE_CENTER); // center the buttons
    }
}
