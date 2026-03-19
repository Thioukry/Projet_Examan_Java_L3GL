package com.example.systeme_gestion_clinique;

import javafx.application.Application;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.awt.event.ActionEvent;
import java.io.IOException;

public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("hello-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 320, 240);
        stage.setTitle(" Systeme de Gestion Clinique");
        stage.setScene(scene);
        stage.show();
    }
    @FXML
    private void login(ActionEvent event) {
        try {
            // Chargement du Dashboard
            FXMLLoader loader = new FXMLLoader(getClass().getResource("dashboard.fxml"));
            Parent root = loader.load();

            // On récupère la fenêtre actuelle et on y met le Dashboard
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.setTitle("Systeme de Gestion  Clinique");
            stage.show();

        } catch (IOException e) {
            e.printStackTrace();
            System.err.println("Erreur : Fichier dashboard.fxml introuvable !");
        }
    }
    public static void main(String[] args){
        launch();
    }
}
