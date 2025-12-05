module com.josephsystems.grafoestaicopreo02 {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.josephsystems.grafoestaicopreo02 to javafx.fxml;
    exports com.josephsystems.grafoestaicopreo02;
}