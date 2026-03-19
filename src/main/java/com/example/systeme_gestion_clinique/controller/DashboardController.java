package com.example.systeme_gestion_clinique.controller;
import com.example.systeme_gestion_clinique.model.RendezVous;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.Objects;

public class DashboardController {


    @FXML
    private StackPane contentArea;

    private void loadView(String fxmlFile) {
        try {
            Parent root =
                    FXMLLoader.load(Objects.requireNonNull(getClass().
                            getResource("/com/example/systeme_gestion_clinique/view/" + fxmlFile)));
            contentArea.getChildren().clear();
            contentArea.getChildren().add(root);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void handleLogout(javafx.event.ActionEvent event) {
        try {

            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/systeme_gestion_clinique/view/login.fxml"));
            Parent root = loader.load();

            Stage stage = new Stage();
            stage.setScene(new Scene(root));
            stage.show();

            Stage currentStage = (Stage) ((javafx.scene.Node) event.getSource()).getScene().getWindow();
            currentStage.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    @FXML
    public void showPatients() {
        loadView("patient.fxml");
    }

    @FXML
    public void showMedecins() {
        loadView("medecin.fxml");
    }

    @FXML
    public void showRendezVous() {
        loadView("rendezvous.fxml");
    }

    @FXML
    public void showFactures() {
        loadView("facture.fxml");
    }

    @FXML
    public void showConsultation() {
        loadView("consultation.fxml");
    }

    @FXML
    private void showUtilisateurs() {
        loadView("utilisateurs.fxml");
    }

    @FXML
    private Button btnDeconnexion;

    @FXML
    public void handleDeconnexion(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/systeme_gestion_clinique/view/login.fxml"));
            Parent root = loader.load();
            Scene scene = new Scene(root);
            Stage stage = (Stage) btnDeconnexion.getScene().getWindow();
            stage.setScene(scene);
            stage.setTitle("Connexion - Système de Gestion Clinique");
            stage.centerOnScreen();
            stage.show();

            System.out.println("Utilisateur déconnecté avec succès.");

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void ouvrirConsultationDepuisDashboard() {
        // On vérifie si un RDV a été mémorisé
        if (RendezVous.selectionne == null) {
            Alert alert = new Alert(Alert.AlertType.WARNING, "Veuillez d'abord sélectionner un rendez-vous dans la liste !");
            alert.show();
            return;
        }

        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/systeme_gestion_clinique/view/consultation.fxml"));
            Parent root = loader.load();
            ConsultationController controller = loader.getController();
            controller.setRdvActuel(RendezVous.selectionne);

            Stage stage = new Stage();
            stage.setScene(new Scene(root));
            stage.setTitle("Consultation en cours");
            stage.show();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}