module com.josephsystems.grafodinamico04 {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.josephsystems.grafodinamico04 to javafx.fxml;
    exports com.josephsystems.grafodinamico04;
}