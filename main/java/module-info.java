module com.example.jhony {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;


    opens com.example.jhony to javafx.fxml;
    exports com.example.jhony;
}