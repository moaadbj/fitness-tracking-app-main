package ulb.controllers.WorkoutSession;

import static ulb.views.FxmlStrings.WORKOUT_SESSION_VIEW;

import javafx.application.Platform;
import javafx.fxml.FXMLLoader;
import javafx.stage.Stage;
import ulb.controllers.GenericController;
import ulb.exceptions.FxmlNotFoundException;
import ulb.models.Exercise.ExerciseProgram;
import ulb.models.Program.Program;
import ulb.utils.TTS.TTS;
import ulb.views.WorkoutSession.WorkoutSessionViewController;
import ulb.views.WorkoutSession.WorkoutSessionViewController.WorkoutSessionListener;

public class WorkoutSessionController extends GenericController implements WorkoutSessionListener {
    private WorkoutSessionViewController viewController;

    private final Program program;

    private Integer exerciseTimer;

    private Thread thread;

    private final TTS tts;

    private boolean muted;

    public WorkoutSessionController(Stage stage, Program program) {
        super();
        if (program == null || program.getSeries().isEmpty()) {
            throw new IllegalArgumentException("Unable to start a program without exercises");
        }
        this.stage = stage;
        this.program = new Program(program);
        this.exerciseTimer = 60;
        this.tts = new TTS();
        this.muted = false;
    }

    @Override
    public void show() throws FxmlNotFoundException {
        this.stage.setOnCloseRequest(event -> {
            if (this.viewController.isTimerRunning()) {
                this.viewController.stopTimer();
            }
            if (this.thread != null && this.thread.isAlive()) {
                this.thread.interrupt(); // Interrupt the current Thread
                this.tts.stopSpeaking();
            }
        });
        super.show();
        this.runExercise();
    }

    /**
     * Run the current exercise by setting the information and speaking the description
     */
    public void runExercise() {
        this.viewController.setMainButtonText("Start");
        this.setExerciseInfo(this.program.getCurrentExercise());
        if (!muted) {
            this.speak(this.program.getCurrentExercise().getDescription());
        }
        if (this.isTimerRequired(this.program.getCurrentExercise())) {
            this.viewController.initializeTimer();
        }
    }

    /**
     * Set the window for the pause of the current exercise
     */
    public void runPause() {
        ExerciseProgram current = this.program.getCurrentExercise();
        if (!muted) {
            this.speak("Pause of " + current.getPause() + " seconds");
        }
        this.viewController.initializeTimer();
        this.viewController.setPause(current.getPause());
        this.viewController.playTimer();
    }

    /**
     * Check if the current exercise requires a timer
     *
     * @return True if the exercise requires a timer, false otherwise
     */
    public boolean isTimerRequired(ExerciseProgram current) { return current.isTimerRequired(); }

    public void setTimer(ExerciseProgram current) {
        if (this.isTimerRequired(current)) {
            this.exerciseTimer = current.getRepetition();
            this.viewController.setTime(this.exerciseTimer.toString());
            this.viewController.showTimer();
        } else {
            this.exerciseTimer = current.getPause();
            this.viewController.stopTimer();
            this.viewController.hideTimer();
        }
    }

    /**
     * Sets the information of the current exercise
     */
    public void setExerciseInfo(ExerciseProgram current) {
        this.viewController.displayExerciseInfo(current);
        this.setTimer(current);
        this.viewController.setTimeSeconds(this.exerciseTimer);
    }

    @Override
    public void speak(String text) {
        if (!muted) {
            if (this.thread != null && this.thread.isAlive()) {
                this.thread.interrupt(); // Interrupt the current Thread
            }
            this.thread = new Thread(() -> { this.tts.speak(text); });
            this.thread.start();
        }
    }

    @Override
    public void nextButtonClicked() {
        try {
            this.nextTask(true);

        } catch (IndexOutOfBoundsException e) {
            Platform.runLater(() -> {
                this.viewController.stopTimer();
                this.viewController.showInfo("This is the last exercise");
                this.stage.close();
                this.thread.interrupt();
            });
        }
    }

    @Override
    public void previousButtonClicked() {
        try {
            this.nextTask(false);
        } catch (IndexOutOfBoundsException e) {
            this.program.setCurrentExerciseIndex(0);
            this.viewController.showError("This is the first exercise");
        }
    }

    /**
     * Proceed to the next task
     *
     * @param isNext True if the next task is the next exercise, false if the next task is the
     *     previous exercise
     * @throws IndexOutOfBoundsException If we've reached the last exercise
     */
    public void nextTask(boolean isNext) throws IndexOutOfBoundsException {
        if (this.program.isProgramPaused()) {
            if (isNext) {
                this.program.nextExercise();
            } else if (this.program.getCurrentExerciseIndex() > 0) {
                this.program.previousExercise();
            }
            this.runExercise();
            this.program.resumeProgram();
            if (this.program.isLastExercise()) {
                this.program.pauseProgram();
            }
        } else {
            if (!isNext) {
                this.program.previousExercise();
                this.runExercise();
            } else {
                this.runPause();
                this.program.pauseProgram();
            }
        }
    }

    @Override
    public void launchExercice() {
        this.viewController.playTimer();
    }

    @Override
    public void pauseExercise() {
        this.viewController.pauseTimer();
    }

    @Override
    public void reset() {
        this.viewController.stopTimer();
        if (this.program.isProgramPaused()) {
            this.runPause();
        } else {
            this.runExercise();
        }
    }

    @Override
    public void mute() {
        this.muted = !this.muted;
        if (this.muted) {
            if (this.thread != null && this.thread.isAlive()) {
                this.thread.interrupt(); // Interrupt the current Thread
            }
            this.tts.stopSpeaking();
        }
    }

    @Override
    protected String getFxmlPath() {
        return WORKOUT_SESSION_VIEW.getFxmlString();
    }

    @Override
    protected void setViewController(FXMLLoader loader) {
        this.viewController = loader.getController();
        this.viewController.setListener(this);
    }
}
