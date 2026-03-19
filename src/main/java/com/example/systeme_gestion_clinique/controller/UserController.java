package com.example.systeme_gestion_clinique.controller;
import javafx.scene.control.PasswordField;
import com.example.systeme_gestion_clinique.model.Utilisateur;
import com.example.systeme_gestion_clinique.model.enums.Role;
import com.example.systeme_gestion_clinique.repository.BaseRepository;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.TextField;

import javafx.scene.control.cell.PropertyValueFactory;
import com.example.systeme_gestion_clinique.util.PasswordUtil;
import javafx.scene.control.*;
        

public class UserController {

    @FXML private TextField txtNom, txtLogin;
    @FXML private PasswordField txtPassword;
    @FXML private ComboBox<Role> comboRole;
    @FXML private TableView<Utilisateur> tableUsers;
    @FXML private TableColumn<Utilisateur, String> colNom, colLogin, colRole;

    private BaseRepository<Utilisateur> repo = new BaseRepository<>(Utilisateur.class);
    private Utilisateur selectedUser;

    @FXML
    public void initialize() {
        // Remplir le ComboBox avec les rôles (ADMIN, MEDECIN, RECEPTIONNISTE)
        comboRole.setItems(FXCollections.observableArrayList(Role.values()));

        // Configurer les colonnes de la table
        colNom.setCellValueFactory(new PropertyValueFactory<>("nom"));
        colLogin.setCellValueFactory(new PropertyValueFactory<>("login"));
        colRole.setCellValueFactory(new PropertyValueFactory<>("role"));

        chargerDonnees();

        // Détecter la sélection dans la table pour la modification
        tableUsers.getSelectionModel().selectedItemProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal != null) {
                selectedUser = newVal;
                txtNom.setText(newVal.getNom());
                txtLogin.setText(newVal.getLogin());
                comboRole.setValue(newVal.getRole());
            }
        });
    }

    @FXML
    public void handleSave() {
        if (txtNom.getText().isEmpty() || txtLogin.getText().isEmpty() || txtPassword.getText().isEmpty()) {
            afficherAlerte("Erreur", "Veuillez remplir tous les champs.");
            return;
        }

        Utilisateur u = new Utilisateur();
        u.setNom(txtNom.getText());
        u.setLogin(txtLogin.getText());
        // On hache le mot de passe avant de l'enregistrer (Sécurité)
        u.setPassword(PasswordUtil.hash(  txtPassword.getText()));
        u.setRole(comboRole.getValue());

        repo.save(u);
        chargerDonnees();
        effacerChamps();
    }

    @FXML
    public void handleUpdate() {
        if (selectedUser != null) {
            selectedUser.setNom(txtNom.getText());
            selectedUser.setLogin(txtLogin.getText());
            if (!txtPassword.getText().isEmpty()) {
                selectedUser.setPassword(PasswordUtil.hash(txtPassword.getText()));
            }
            selectedUser.setRole(comboRole.getValue());

            repo.update(selectedUser);
            chargerDonnees();
            effacerChamps();
        }
    }

    private void chargerDonnees() {
        tableUsers.setItems(FXCollections.observableArrayList(repo.findAll()));
    }

    private void effacerChamps() {
        txtNom.clear();
        txtLogin.clear();
        txtPassword.clear();
        comboRole.setValue(null);
        selectedUser = null;
    }

    private void afficherAlerte(String titre, String message) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle(titre);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
