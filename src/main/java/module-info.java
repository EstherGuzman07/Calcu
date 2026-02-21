module Calcu {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;

    opens org.example to javafx.fxml, javafx.controls, javafx.graphics;
}