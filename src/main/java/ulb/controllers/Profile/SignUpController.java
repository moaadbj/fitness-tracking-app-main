package ulb.controllers.Profile;

import static ulb.views.FxmlStrings.PROFILE_SIGNUP_VIEW;

import java.sql.SQLException;
import java.util.Arrays;
import javafx.fxml.FXMLLoader;
import javafx.stage.Stage;
import ulb.controllers.GenericController;
import ulb.db.DatabaseManager;
import ulb.db.Profile.ProfileDAO;
import ulb.exceptions.FxmlNotFoundException;
import ulb.models.Profile.Profile;
import ulb.views.Profile.ProfileSignUpViewController;

public class SignUpController
    extends GenericController implements ProfileSignUpViewController.SignUpViewListener {

    public interface SignUpListener {
        void signUp(Profile profile);
    }
    private Profile profile;

    private boolean isEdit;

    private final SignUpListener listener;

    private final ProfileDAO profileDAO;

    private ProfileSignUpViewController viewController;

    public SignUpController(Stage signUpStage, SignUpListener listener) {
        super();
        this.stage = signUpStage;
        this.listener = listener;
        this.profileDAO = DatabaseManager.getInstance().createProfileDAO();
    }

    public SignUpController(Stage signUpStage, SignUpListener listener, Profile profile) {
        this(signUpStage, listener);
        this.profile = profile;
    }

    public void show(final Profile profile) throws FxmlNotFoundException {
        super.show();
        if (profile != null) {
            this.viewController.setProfileInView(profile);
            this.isEdit = true;
        }
    }

    @Override
    public void signUp(String name, String password, String age, String weight, String height,
                       double pushUps, double sitUps, double pullUps) {
        try {
            if (this.isEdit) {
                this.editProfile(name, password, age, weight, height, pushUps, sitUps, pullUps);
            } else {
                this.createProfile(name, password, age, weight, height, pushUps, sitUps, pullUps);
            }
            this.stage.close();
        } catch (final SQLException e) {
            this.viewController.showError("Unable to create the profile.");
        }
    }

    @Override
    protected String getFxmlPath() {
        return PROFILE_SIGNUP_VIEW.getFxmlString();
    }

    @Override
    protected void setViewController(FXMLLoader loader) {
        this.viewController = loader.getController();
        this.viewController.setListener(this);
    }

    private void createProfile(String name, String password, String age, String weight,
                               String height, double pushUps, double sitUps, double pullUps)
        throws SQLException {
        final Profile profile =
            new Profile(name, password, Arrays.asList((int)pushUps, (int)sitUps, (int)pullUps),
                        Arrays.asList(Integer.parseInt(age), Integer.parseInt(weight),
                                      Integer.parseInt(height)));
        this.profileDAO.insert(profile);
        this.listener.signUp(profile);
    }

    private void editProfile(String name, String password, String age, String weight, String height,
                             double pushUps, double sitUps, double pullUps) throws SQLException {
        int id = this.profile.getId();
        final Profile profile =
            new Profile(id, name, password, Arrays.asList((int)pushUps, (int)sitUps, (int)pullUps),
                        Arrays.asList(Integer.parseInt(age), Integer.parseInt(weight),
                                      Integer.parseInt(height)));
        this.profileDAO.update(profile);
    }
}
