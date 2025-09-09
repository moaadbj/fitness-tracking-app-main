module ulb {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.base;
    requires java.sql;
    requires java.desktop;
    requires java.sql.rowset;
    requires org.controlsfx.controls;
    requires org.apache.commons.csv;

    requires kernel;
    requires layout;
    requires io;
    requires freetts;

    opens ulb;
    // ========CONTROLLERS===========
    opens ulb.controllers.Application to javafx.graphics;
    opens ulb.controllers.Exercise to javafx.graphics;
    opens ulb.controllers.Profile to javafx.graphics;
    opens ulb.controllers.Program to javafx.graphics;
    opens ulb.controllers.WorkoutSession to javafx.graphics;
    // ========MODELS===========
    opens ulb.models.Exercise to javafx.base;
    opens ulb.models.Muscle to javafx.base;
    opens ulb.models.Profile to javafx.base;
    opens ulb.models.Program to javafx.base;
    opens ulb.utils.TTS to javafx.base;
    // ========VIEWS===========
    opens ulb.views.Application to javafx.fxml;
    opens ulb.views.Exercise to javafx.fxml;
    opens ulb.views.Profile to javafx.fxml;
    opens ulb.views.Program to javafx.fxml;
    opens ulb.views.WorkoutSession to javafx.fxml;
    // ========DB===========
    opens ulb.db to java.sql;
}
