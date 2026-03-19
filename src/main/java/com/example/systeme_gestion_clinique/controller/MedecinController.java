package com.example.systeme_gestion_clinique.controller;
import com.example.systeme_gestion_clinique.model.Medecin;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import com.example.systeme_gestion_clinique.service.MedecinService;

import java.util.List;

public class MedecinController {

    @FXML private TableView<Medecin> tableMedecins;
    @FXML private TableColumn<Medecin, Long> colId;
    @FXML private TableColumn<Medecin, String> colNom;
    @FXML private TableColumn<Medecin, String> colPrenom;
    @FXML private TableColumn<Medecin, String> colSpecialite;
    @FXML private TableColumn<Medecin, String> colTelephone;

    @FXML private TextField nomField;
    @FXML private TextField prenomField;
    @FXML private TextField specialiteField;
    @FXML private TextField telephoneField;
    @FXML private TextField rechercheField;

    private ObservableList<Medecin> listeMedecins = FXCollections.observableArrayList();
    private MedecinService medecinService = new MedecinService();

    @FXML
    public void initialize() {
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colNom.setCellValueFactory(new PropertyValueFactory<>("nom"));
        colPrenom.setCellValueFactory(new PropertyValueFactory<>("prenom"));
        colSpecialite.setCellValueFactory(new PropertyValueFactory<>("specialite"));
        colTelephone.setCellValueFactory(new PropertyValueFactory<>("telephone"));

        chargerMedecins();
    }

    private void chargerMedecins() {
        listeMedecins.clear();
        List<Medecin> medecins = medecinService.listerMedecins();
        listeMedecins.addAll(medecins);
        tableMedecins.setItems(listeMedecins);
    }

    @FXML
    public void ajouterMedecin() {
        Medecin medecin = new Medecin();
        medecin.setNom(nomField.getText());
        medecin.setPrenom(prenomField.getText());
        medecin.setSpecialite(specialiteField.getText());
        medecin.setTelephone(telephoneField.getText());

        medecinService.ajouterMedecin();
        chargerMedecins();
    }

    @FXML
    public void modifierMedecin() {
        Medecin medecin = tableMedecins.getSelectionModel().getSelectedItem();
        if (medecin != null) {
            medecin.setNom(nomField.getText());
            medecin.setPrenom(prenomField.getText());
            medecin.setSpecialite(specialiteField.getText());
            medecin.setTelephone(telephoneField.getText());

            medecinService.modifierMedecin();
            chargerMedecins();
        }
    }

    @FXML
    public void supprimerMedecin() {
        Medecin medecin = tableMedecins.getSelectionModel().getSelectedItem();
        if (medecin != null) {
            medecinService.supprimerMedecin(medecin.getId());
            chargerMedecins();
        }
    }

    @FXML
    public void rechercherMedecin() {
        String keyword = rechercheField.getText();
        if (keyword.isEmpty()) {
            chargerMedecins();
        } else {
            listeMedecins.clear();
            List<Medecin> result = medecinService.listerMedecins().stream()
                    .filter(m -> {
                        return m.getNom().toLowerCase().contains(keyword.toLowerCase());
                    })
                    .toList();
            listeMedecins.addAll(result);
            tableMedecins.setItems(listeMedecins);
        }
    }

    @FXML
    public void selectionnerMedecin() {
        Medecin medecin = tableMedecins.getSelectionModel().getSelectedItem();
        if (medecin != null) {
            nomField.setText(medecin.getNom());
            prenomField.setText(medecin.getPrenom());
            specialiteField.setText(medecin.getSpecialite());
            telephoneField.setText(medecin.getTelephone());
        }
    }
}