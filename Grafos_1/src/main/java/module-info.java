module com.josephsystems.grafos_1 {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.josephsystems.grafos_1 to javafx.fxml;
    exports com.josephsystems.grafos_1;
    exports com.josephsystems.grafos_1.Controller;
    opens com.josephsystems.grafos_1.Controller to javafx.fxml;
    exports com.josephsystems.grafos_1.Entity;
    opens com.josephsystems.grafos_1.Entity to javafx.fxml;
}