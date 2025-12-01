package controller;

import Model.CLIENT;
import Model.CLIENTDAO;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.Alert.AlertType;

public class CreationClientController {

    @FXML private TextField nomField;
    @FXML private TextField prenomField;
    @FXML private RadioButton hommeRadio;
    @FXML private RadioButton femmeRadio;
    @FXML private DatePicker dateNaissanceField;
    @FXML private ChoiceBox<String> categorieBox;
    @FXML private TextField adresseField;
    @FXML private TextField telephoneField;
    @FXML private TextField emailField;
    @FXML private Button creerButton;

    @FXML
    public void initialize() {

        // Remplir la liste des catégories
        categorieBox.getItems().addAll("Particulier", "Professionnel");

        // Action bouton
        creerButton.setOnAction(e -> createClient());
    }

    private void createClient() {
        try {
            // Vérification rapide des champs
            if (nomField.getText().isEmpty() || prenomField.getText().isEmpty()) {
                showAlert("Erreur", "Le nom et le prénom sont obligatoires !");
                return;
            }

            if (dateNaissanceField.getValue() == null) {
                showAlert("Erreur", "Veuillez choisir une date de naissance.");
                return;
            }

            if (categorieBox.getValue() == null) {
                showAlert("Erreur", "Veuillez sélectionner une catégorie.");
                return;
            }

            // Déterminer le genre
            int genre = hommeRadio.isSelected() ? 1 : femmeRadio.isSelected() ? 0 : -1;
            if (genre == -1) {
                showAlert("Erreur", "Veuillez choisir le genre.");
                return;
            }

            // Création de l'objet client
            CLIENT client = new CLIENT(
                    nomField.getText(),
                    prenomField.getText(),
                    genre,
                    java.sql.Date.valueOf(dateNaissanceField.getValue()),
                    categorieBox.getValue(),
                    adresseField.getText(),
                    telephoneField.getText(),
                    emailField.getText(),
                    null
            );

            CLIENTDAO dao = new CLIENTDAO();
            boolean success = dao.createClient(client);

            if (success) {
                showAlert("Succès", "Client créé avec succès !");
                clearForm();
            } else {
                showAlert("Erreur", "Échec de la création du client.");
            }

        } catch (Exception ex) {
            ex.printStackTrace();
            showAlert("Exception", "Une erreur est survenue : " + ex.getMessage());
        }
    }

    /** Nettoyer les champs après succès */
    private void clearForm() {
        nomField.clear();
        prenomField.clear();
        hommeRadio.setSelected(false);
        femmeRadio.setSelected(false);
        dateNaissanceField.setValue(null);
        categorieBox.setValue(null);
        adresseField.clear();
        telephoneField.clear();
        emailField.clear();
    }

    /** Petite fenêtre d’alerte réutilisable */
    private void showAlert(String titre, String message) {
        Alert a = new Alert(AlertType.INFORMATION);
        a.setTitle(titre);
        a.setHeaderText(null);
        a.setContentText(message);
        a.showAndWait();
    }
}
