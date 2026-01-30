module com.example.afleveringsfeltet {
    requires javafx.controls;
    requires javafx.fxml;

    requires com.dlsc.formsfx;

    opens com.example.afleveringsfeltet to javafx.fxml;
    exports com.example.afleveringsfeltet;
}