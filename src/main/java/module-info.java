module org.example.phase_2 {
    requires javafx.controls;
    requires javafx.fxml;


    opens org.example.phase_2 to javafx.fxml;
    exports org.example.phase_2;
}