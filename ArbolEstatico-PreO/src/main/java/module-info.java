module com.josephsystems.arbolestaticopreo {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.josephsystems.arbolestaticopreo to javafx.fxml;
    exports com.josephsystems.arbolestaticopreo;
    exports com.josephsystems.arbolestaticopreo.Controller;
    opens com.josephsystems.arbolestaticopreo.Controller to javafx.fxml;
}