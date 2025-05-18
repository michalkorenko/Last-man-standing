module org.example.lastmanstadning {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;
    requires javafx.media;


    opens org.example.lastmanstadning to javafx.fxml;
    exports org.example.lastmanstadning;
}