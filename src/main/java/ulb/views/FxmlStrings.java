package ulb.views;

public enum FxmlStrings {
    // APPLICATION
    APPLICATION_VIEW("/fxml/Application/ApplicationView.fxml"),

    // EXERCISE
    EXERCISE_CREATION_VIEW("/fxml/Exercise/ExerciseCreationView.fxml"),
    EXERCISE_DETAILS_VIEW("/fxml/Exercise/ExerciseDetailsView.fxml"),
    EXERCISE_ITEM_VIEW("/fxml/Exercise/ExerciseItemView.fxml"),
    EXERCISE_MENU_VIEW("/fxml/Exercise/ExerciseMenuView.fxml"),

    // PROFILE
    PROFILE_LOGIN_VIEW("/fxml/Profile/ProfileLogInView.fxml"),
    PROFILE_MENU_VIEW("/fxml/Profile/ProfileMenuView.fxml"),
    PROFILE_SIGNUP_VIEW("/fxml/Profile/ProfileSignUpView.fxml"),

    // PROGRAM
    EXERCISE_SELECTION_VIEW("/fxml/Program/ExerciseSelectionView.fxml"),
    PROGRAM_CREATION_VIEW("/fxml/Program/ProgramCreationView.fxml"),
    PROGRAM_DETAILS_VIEW("/fxml/Program/ProgramDetailsView.fxml"),
    PROGRAM_ITEM_VIEW("/fxml/Program/ProgramItemView.fxml"),
    PROGRAM_MENU_VIEW("/fxml/Program/ProgramMenuView.fxml"),

    // WORKOUT SESSION
    WORKOUT_SESSION_VIEW("/fxml/WorkoutSession/WorkoutSessionView.fxml");

    private final String fxmlString;

    FxmlStrings(String fxmlString) { this.fxmlString = fxmlString; }

    public String getFxmlString() { return fxmlString; }
}
