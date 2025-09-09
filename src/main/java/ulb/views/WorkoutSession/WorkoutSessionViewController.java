package ulb.views.WorkoutSession;
import java.io.File;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.text.Text;
import javafx.util.Duration;
import ulb.models.Exercise.ExerciseProgram;
import ulb.views.GenericViewController;
import ulb.views.WorkoutSession.WorkoutSessionViewController.WorkoutSessionListener;

public class WorkoutSessionViewController extends GenericViewController<WorkoutSessionListener> {

    public interface WorkoutSessionListener {
        void nextButtonClicked();
        void previousButtonClicked();
        void launchExercice();

        void pauseExercise();
        void reset();

        void speak(String text);

        void mute();
    }

    @FXML private Button mainButton;

    @FXML private Button muteButton;

    @FXML private Label titleLabel;

    @FXML private Text timer;

    @FXML private Button resetTimer;

    @FXML private ImageView image;

    private Integer timeSeconds;

    private Timeline timeline;

    @FXML private TextArea descriptionText;

    public void setTimeSeconds(Integer time) { this.timeSeconds = time; }

    public void setTitleLabel(String title) { this.titleLabel.setText(title); }

    @FXML
    public void onMuteButtonClicked() {
        if (this.muteButton.getText().equals("Mute")) {
            this.muteButton.setText("Unmute");
        } else {
            this.muteButton.setText("Mute");
        }
        this.listener.mute();
    }

    public void setDescriptionText(String description) {
        this.descriptionText.setText(description);
    }

    public void displayExerciseInfo(ExerciseProgram exProgram) {
        this.setTitleLabel(exProgram.getName());
        String description = "Do " + exProgram.getRepetition() + " " + exProgram.getUnity() +
                             " of " + exProgram.getName() + "\n" + exProgram.getDescription();
        this.setDescriptionText(description);
        this.displayImage(exProgram.getExerciseImage());
    }

    /**
     * Configures the winodw to display the pause screen and informations
     *
     * @param pause the duration of the pause
     */
    public void setPause(int pause) {
        this.setTitleLabel("Pause");
        this.setDescriptionText("Rest");
        this.setTimeSeconds(pause);
        this.showTimer();
    }

    /**
     * Initializes the timer
     */
    public void initializeTimer() {
        if (this.timeline != null) {
            this.timeline.stop();
        }
        this.setTime(this.timeSeconds.toString());
        // Update the label every second
        this.timeline = new Timeline();
        this.timeline.setCycleCount(Timeline.INDEFINITE);
        this.timeline.getKeyFrames().add(new KeyFrame(Duration.seconds(1), event -> {
            this.timeSeconds--;
            this.setTime(this.timeSeconds.toString());
            if (this.timeSeconds <= 0) {
                this.timeline.stop();
                this.listener.nextButtonClicked();
            } else {
                this.listener.speak(this.timeSeconds.toString());
            }
        }));
    }

    public Timeline getTimeline() { return this.timeline; }

    public void setTime(String time) { this.timer.setText(time); }

    public void hideTimer() {
        this.timer.setVisible(false);
        this.resetTimer.setVisible(false);
        this.mainButton.setVisible(false);
    }

    public void showTimer() {
        this.timer.setVisible(true);
        this.resetTimer.setVisible(true);
        this.mainButton.setVisible(true);
    }

    public void displayImage(String path) {
        File file = new File(path);
        if (file.exists() && !file.isDirectory()) {
            this.image.setImage(new Image(file.toURI().toString()));
        }
    }

    public void stopTimer() {
        if (this.timeline != null) {
            this.timeline.stop();
        }
    }

    public void pauseTimer() {
        this.mainButton.setText("Start");
        this.timeline.pause();
    }

    public void playTimer() {
        this.mainButton.setText("Pause");
        this.timeline.play();
    }

    public boolean isTimerRunning() { return this.timeline != null; }

    public void setMainButtonText(String text) { this.mainButton.setText(text); }

    @FXML
    void nextButtonClicked() {
        this.listener.nextButtonClicked();
    }

    @FXML
    void previousButtonClicked() {
        this.listener.previousButtonClicked();
    }

    @FXML
    void onMainButtonClicked() {
        if (this.mainButton.getText().equals("Start")) {
            this.listener.launchExercice();
            this.mainButton.setText("Pause");
        } else {
            this.listener.pauseExercise();
            this.mainButton.setText("Start");
        }
    }

    @FXML
    void onResetButtonClicked() {
        this.mainButton.setText("Start");
        this.listener.reset();
    }
}
