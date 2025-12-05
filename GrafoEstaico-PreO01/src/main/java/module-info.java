module com.josephsystems.grafoestaicopreo01 {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.josephsystems.grafoestaicopreo01 to javafx.fxml;
    exports com.josephsystems.grafoestaicopreo01;
}