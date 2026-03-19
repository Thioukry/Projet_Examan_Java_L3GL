package com.example.systeme_gestion_clinique.controller;

import com.example.systeme_gestion_clinique.model.*;
import com.example.systeme_gestion_clinique.repository.BaseRepository;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import com.example.systeme_gestion_clinique.model.Patient;

public class PatientController {

    @FXML private TextField txtSearch, txtNom, txtPrenom, txtTel, txtGS, txtAdresse;
    @FXML private DatePicker dateNaiss;
    @FXML private ComboBox<String> comboSexe;
    @FXML private TextArea txtAntecedents;

    @FXML private TableView<Patient> tablePatients;
    @FXML private TableColumn<Patient, String> colNom, colPrenom, colTel, colGS;

    private final BaseRepository<Patient> repo = new BaseRepository<>(Patient.class);
    private final ObservableList<Patient> masterData = FXCollections.observableArrayList();
    private Patient selectedPatient; // Stocke le patient sélectionné pour modification/suppression

    @FXML
    public void initialize() {
        // Configuration des colonnes
        colNom.setCellValueFactory(new PropertyValueFactory<>("nom"));
        colPrenom.setCellValueFactory(new PropertyValueFactory<>("prenom"));
        colTel.setCellValueFactory(new PropertyValueFactory<>("telephone"));
        colGS.setCellValueFactory(new PropertyValueFactory<>("groupeSanguin"));

        comboSexe.setItems(FXCollections.observableArrayList("Masculin", "Féminin"));

        // Charger les données
        chargerDonnees();

        // Gestion de la sélection dans la table
        tablePatients.getSelectionModel().selectedItemProperty().addListener((obs, oldSelection, newSelection) -> {
            if (newSelection != null) {
                selectionnerPatient(newSelection);
            }
        });

        // Mise en place de la recherche dynamique
        setupSearch();
    }

    // --- ACTION : AJOUTER OU MODIFIER ---
    @FXML
    public void handleEnregistrer() {
        if (selectedPatient == null) {
            // Mode AJOUT
            Patient p = new Patient();
            remplirObjet(p);
            repo.save(p);
        } else {
            // Mode MODIFICATION
            remplirObjet(selectedPatient);
            repo.update(selectedPatient);
        }
        chargerDonnees();
        nettoyerChamps();
    }

    // --- ACTION : SUPPRIMER ---
    @FXML
    public void handleSupprimer() {
        if (selectedPatient != null) {
            Alert alert = new Alert(Alert.AlertType.CONFIRMATION, "Supprimer ce patient ?", ButtonType.YES, ButtonType.NO);
            alert.showAndWait();

            if (alert.getResult() == ButtonType.YES) {
                repo.delete(selectedPatient.getId());
                chargerDonnees();
                nettoyerChamps();
            }
        }
    }

    // --- CHARGER LES DONNÉES ---
    private void chargerDonnees() {
        masterData.clear();
        masterData.addAll(repo.findAll());
        tablePatients.setItems(masterData);
    }

    // --- SÉLECTIONNER (Remplir le formulaire) ---
    private void selectionnerPatient(Patient p) {
        selectedPatient = p;
        txtNom.setText(p.getNom());
        txtPrenom.setText(p.getPrenom());
        txtTel.setText(p.getTelephone());
        txtGS.setText(p.getGroupeSanguin());
        txtAdresse.setText(p.getAdresse());
        dateNaiss.setValue(p.getDateNaissance());
        comboSexe.setValue(p.getSexe());
        txtAntecedents.setText(p.getAntecedentsMedicaux());
    }

    // --- RECHERCHE DYNAMIQUE ---
    private void setupSearch() {
        FilteredList<Patient> filteredData;
        filteredData = new FilteredList<Patient>(masterData, p -> true);
        txtSearch.textProperty().addListener((observable, oldValue, newValue) -> {
            filteredData.setPredicate(patient -> {
                if (newValue == null || newValue.isEmpty()) return true;
                String lowerCaseFilter = newValue.toLowerCase();

                return patient.getNom().toLowerCase().contains(lowerCaseFilter) ||
                        patient.getPrenom().toLowerCase().contains(lowerCaseFilter) ||
                        patient.getTelephone().contains(lowerCaseFilter);
            });
        });
        tablePatients.setItems(filteredData);
    }

    private void remplirObjet(Patient p) {
        p.setNom(txtNom.getText());
        p.setPrenom(txtPrenom.getText());
        p.setTelephone(txtTel.getText());
        p.setGroupeSanguin(txtGS.getText());
        p.setAdresse(txtAdresse.getText());
        p.setDateNaissance(dateNaiss.getValue());
        p.setSexe(comboSexe.getValue());
        p.setAntecedentsMedicaux(txtAntecedents.getText());
    }

    @FXML
    public void nettoyerChamps() {
        selectedPatient = null;
        txtNom.clear();
        txtPrenom.clear();
        txtTel.clear();
        txtGS.clear();
        txtAdresse.clear();
        dateNaiss.setValue(null);
        comboSexe.setValue(null);
        txtAntecedents.clear();
        tablePatients.getSelectionModel().clearSelection();
    }
}