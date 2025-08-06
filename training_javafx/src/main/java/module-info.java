module com.example.training_javafx {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;


    opens com.example.training_javafx to javafx.fxml;
    exports com.example.training_javafx;
}