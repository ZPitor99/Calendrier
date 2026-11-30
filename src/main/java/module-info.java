module org.example.deuxiemeprojet {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;

    opens org.example.deuxiemeprojet to javafx.fxml;

    exports vue;
    exports modele;
    exports controleur;
}