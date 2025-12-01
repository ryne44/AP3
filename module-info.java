module Rayane.JavaFXml {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    opens controller to javafx.fxml;
    opens Model to javafx.base, javafx.fxml;  // ← Changez cette ligne
    
    exports controller;
}