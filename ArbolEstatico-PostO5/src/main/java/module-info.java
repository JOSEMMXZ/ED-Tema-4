module com.josephsystems.arbolestaticoposto5 {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.josephsystems.arbolestaticoposto5 to javafx.fxml;
    exports com.josephsystems.arbolestaticoposto5;
}