module com.museu.museutrezemaio {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;

    opens com.museu.museutrezemaio to javafx.fxml;
    opens com.museu.museutrezemaio.controller to javafx.fxml;
    opens com.museu.museutrezemaio.model to javafx.base;

    exports com.museu.museutrezemaio;
}