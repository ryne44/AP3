package controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.stage.Stage;

import java.io.IOException;

public class MainController {

    @FXML
    private Button creationClientButton;

    @FXML
    private Button gestionClientButton;

    @FXML
    private Button creationCompteButton;

    @FXML
    private Button gestionCompteButton;

    @FXML
    public void initialize() {
        // Associer les actions aux boutons
        creationClientButton.setOnAction(e -> ouvrirFenetre("creationClient", "Création Client"));
        gestionClientButton.setOnAction(e -> ouvrirFenetre("gestionClient", "Gestion Client"));
        creationCompteButton.setOnAction(e -> ouvrirFenetre("creationCompte", "Création Compte"));
        gestionCompteButton.setOnAction(e -> ouvrirFenetre("gestionCompte", "Gestion Compte"));
    }

    /**
     * Méthode générique pour ouvrir une nouvelle fenêtre FXML
     * @param fxml nom du fichier FXML (sans .fxml)
     * @param titre titre de la fenêtre
     */
    private void ouvrirFenetre(String fxml, String titre) {
        try {
            // Correct chemin pour ton projet
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/Rayane/view/" + fxml + ".fxml"));
            Parent root = loader.load();

            Stage stage = new Stage();
            stage.setTitle(titre);
            stage.setScene(new Scene(root));
            stage.show();
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }
}
