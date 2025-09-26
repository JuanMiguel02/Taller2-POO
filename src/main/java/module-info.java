module juan.demo {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;


    opens juan.demo to javafx.fxml;
    exports juan.demo;
}