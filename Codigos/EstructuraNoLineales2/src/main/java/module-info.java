module com.darvinsystems.estructuranolineales2 {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.darvinsystems.estructuranolineales2 to javafx.fxml;
    exports com.darvinsystems.estructuranolineales2;
    exports com.darvinsystems.estructuranolineales2.controller;
    opens com.darvinsystems.estructuranolineales2.controller to javafx.fxml;
}