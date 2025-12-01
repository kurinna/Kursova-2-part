module org.example.kursova_kg {
    requires javafx.controls;
    requires javafx.fxml;


    opens org.example.kursova_kg to javafx.fxml;
    exports org.example.kursova_kg;
}