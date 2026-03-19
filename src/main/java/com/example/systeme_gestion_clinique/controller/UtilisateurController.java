package com.example.systeme_gestion_clinique.controller;
import com.example.systeme_gestion_clinique.model.enums.Role;
import com.example.systeme_gestion_clinique.model.Utilisateur;
import javafx.scene.control.Alert;
import com.example.systeme_gestion_clinique.repository.BaseRepository;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.net.URL;
import java.util.ResourceBundle;

    public class UtilisateurController implements Initializable {

        @FXML private TextField txtNom;
        @FXML private TextField txtPrenom;
        @FXML private TextField txtEmail;
        @FXML private PasswordField txtPassword;
        @FXML private ComboBox<String> comboRole;

        @FXML private TableView<Utilisateur> tableUsers;
        @FXML private TableColumn<Utilisateur, String> colNom;
        @FXML private TableColumn<Utilisateur, String> colPrenom;
        @FXML private TableColumn<Utilisateur, String> colEmail;
        @FXML private TableColumn<Utilisateur, String> colRole;

        private BaseRepository<Utilisateur> repo = new BaseRepository<>(Utilisateur.class);

        @Override
        public void initialize(URL location, ResourceBundle resources) {
            // 1. Remplir la liste des rôles
            comboRole.setItems(FXCollections.observableArrayList("ADMIN", "MEDECIN", "SECRETAIRE"));

            // 2. Configurer les colonnes du tableau
            colNom.setCellValueFactory(new PropertyValueFactory<>("nom"));
            colPrenom.setCellValueFactory(new PropertyValueFactory<>("prenom"));
            colEmail.setCellValueFactory(new PropertyValueFactory<>("email"));
            colRole.setCellValueFactory(new PropertyValueFactory<>("role"));

            // 3. Charger les données
            chargerDonnees();
        }

        @FXML
        private void handleSave() {
            if (txtNom.getText().isEmpty() || txtEmail.getText().isEmpty() || comboRole.getValue() == null) {
                new Alert(Alert.AlertType.WARNING, "Veuillez remplir les champs obligatoires !").show();
                return;
            }

            try {
                Utilisateur user = new Utilisateur();
                user.setNom(txtNom.getText());
                user.setPrenom(txtPrenom.getText());
                user.setLogin(txtEmail.getText());
                user.setPassword(txtPassword.getText()); // Idéalement, à crypter plus tard
                user.setRole(Role.valueOf(comboRole.getValue()));

                repo.save(user);

                effacerChamps();
                chargerDonnees();

                new Alert(Alert.AlertType.INFORMATION, "Utilisateur enregistré !").show();
            } catch (Exception e) {
                e.printStackTrace();
                new Alert(Alert.AlertType.ERROR, "Erreur lors de l'enregistrement").show();
            }
        }

        @FXML
        private void handleDelete() {
            Utilisateur selected = tableUsers.getSelectionModel().getSelectedItem();
            if (selected != null) {
                repo.delete(selected.getId());
                chargerDonnees();
            } else {
                new Alert(Alert.AlertType.WARNING, "Sélectionnez un utilisateur à supprimer").show();
            }
        }

        private void chargerDonnees() {
            ObservableList<Utilisateur> users = FXCollections.observableArrayList(repo.findAll());
            tableUsers.setItems(users);
        }

        private void effacerChamps() {
            txtNom.clear();
            txtPrenom.clear();
            txtEmail.clear();
            txtPassword.clear();
            comboRole.setValue(null);
        }
    }

