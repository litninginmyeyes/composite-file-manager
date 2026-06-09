module org.example.task13 {
    requires javafx.controls;
    requires javafx.fxml;


    opens org.example.task13 to javafx.fxml;
    exports org.example.task13;
}