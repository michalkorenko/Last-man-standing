module org.example.lastmanstadning {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;


    opens org.example.lastmanstadning to javafx.fxml;
    exports org.example.lastmanstadning;
}