package com.example.systeme_gestion_clinique.controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.layout.BorderPane;

import java.io.IOException;

public class MainController{
@FXML
    private BorderPane mainPane; // Le BorderPane principal

    private void loadPage(String fxmlFile) {
        try {
            // Charge le fichier FXML de la page demandée
            Node node = FXMLLoader.load(getClass().getResource("/view/" + fxmlFile + ".fxml"));
            // L'injecte au centre du BorderPane
            mainPane.setCenter(node);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void handleMenuPatient() {
        loadPage("patient");
    }
    @FXML
    private void handleMenuConsultation() {
        loadPage("consultation");
    }
    @FXML
    private void handleMenuFacture() {
        loadPage("facture");
    }
    @FXML
    private void handleMenuRendez_Vous() {
        loadPage("rendez_vous");
    }


}

