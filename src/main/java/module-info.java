module DungeonsAndDragonsUtil {
    requires javafx.controls;
    requires javafx.fxml;
    requires com.fasterxml.jackson.databind;

    opens controller to javafx.fxml;
    opens model to com.fasterxml.jackson.databind;
    opens model.constants to com.fasterxml.jackson.databind;

    exports controller;
    exports logic.dice;
    exports gui;
}