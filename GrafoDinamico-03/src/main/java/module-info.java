module com.josephsystems.grafodinamico03 {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.josephsystems.grafodinamico03 to javafx.fxml;
    exports com.josephsystems.grafodinamico03;
}