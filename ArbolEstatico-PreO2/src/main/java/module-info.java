module com.josephsystems.arbolestaticopreo2 {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.josephsystems.arbolestaticopreo2 to javafx.fxml;
    exports com.josephsystems.arbolestaticopreo2;
}