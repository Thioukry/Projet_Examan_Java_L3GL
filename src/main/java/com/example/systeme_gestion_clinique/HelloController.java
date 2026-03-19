package com.example.systeme_gestion_clinique;
import com.example.systeme_gestion_clinique.model.Utilisateur;
import com.example.systeme_gestion_clinique.repository.BaseRepository;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;

public class HelloController {

    @FXML
    private TextField txtEmail;

    @FXML
    private PasswordField txtPassword;
   // private BaseRepository<Utilisateur> repo = new BaseRepository<>(Utilisateur.class);


    public void changerScene(ActionEvent event, String fxmlFile, String titre) {
        try {
            Parent root = FXMLLoader.load(getClass().getResource(fxmlFile));
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();

            Scene scene = new Scene(root);
            stage.setScene(scene);
            stage.setTitle(titre);
            stage.show();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    @FXML
    protected void onHelloButtonClick(ActionEvent event) {
        String loginSaisi = txtEmail.getText().trim();
        String passwordSaisi = txtPassword.getText().trim();

        System.out.println("LOGIN: " + loginSaisi);
        System.out.println("PASSWORD: " + passwordSaisi);

        var em = com.example.systeme_gestion_clinique.util.HibernateUtil.getEntityManager();

        try {
            var query = em.createQuery(
                    "SELECT u FROM Utilisateur u WHERE u.login = :l",
                    Utilisateur.class);

            query.setParameter("l", loginSaisi);

            var resultats = query.getResultList();

            if (resultats.isEmpty()) {
                showError("Utilisateur introuvable !");
                return;
            }
            Utilisateur user = resultats.get(0);
            if (!user.getPassword().equals(passwordSaisi)) {
                showError("Mot de passe incorrect !");
                return;
            }
            loadDashboard(event);

        } catch (Exception e) {
            e.printStackTrace();
            showError("Erreur lors de la connexion !");
        } finally {
            em.close();
        }
    }
    private void loadDashboard(ActionEvent event) throws IOException {
        try {
            FXMLLoader fxmlLoader =
                    new FXMLLoader(getClass()
                            .getResource("/com/example/systeme_gestion_clinique/view/dashboard.fxml"));
            Scene scene = new Scene(fxmlLoader.load());

            Stage stage = new Stage();
            stage.setTitle("Système de Gestion Clinique - Tableau de Bord");
            stage.setScene(scene);
            stage.setMaximized(true);
            stage.show();
            ((Node) (event.getSource())).getScene().getWindow().hide();
            System.out.println("Fenêtre de login fermée."); // TEST 3
            ((javafx.scene.Node) (event.getSource())).getScene().getWindow().hide();
        } catch (Exception e) {
            System.out.println("ERREUR LORS DU CHARGEMENT DU DASHBOARD :");
            e.printStackTrace(); // C'est ici que tu verras le vrai problème
        }
    }
    private void showError(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Erreur");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}






