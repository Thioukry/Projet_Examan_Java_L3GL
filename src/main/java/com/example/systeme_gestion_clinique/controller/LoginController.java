package com.example.systeme_gestion_clinique.controller;
import com.example.systeme_gestion_clinique.model.Utilisateur;
import com.example.systeme_gestion_clinique.util.HibernateUtil;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.NoResultException;
import jakarta.persistence.Persistence;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;
import javafx.scene.control.PasswordField;
import javafx.stage.Stage;
import java.awt.*;
import java.io.IOException;
public class LoginController {
    @FXML
    private TextField txtLogin;
    @FXML private PasswordField txtPassword;
    private EntityManagerFactory emf = Persistence.createEntityManagerFactory("cliniquepu");

    @FXML

    public void handleLogin() {
        System.out.println("Connexion en cours");
        String login = txtLogin.getText();
        String password = txtPassword.getText();
        // TEST SIMPLE (tu peux remplacer par base de données après)
        if (login.equals("admin") && password.equals("1234")) {
            try {
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/dashboard.fxml"));
                Parent root = loader.load();

                Stage stage = (Stage) txtLogin.getScene().getWindow();
                stage.setScene(new Scene(root));
                stage.show();

            } catch (Exception e) {
                e.printStackTrace();
            }
        } else {
            System.out.println("Identifiants incorrects");
        }
    }
}
        /*if(login.isEmpty() || password.isEmpty()) {
         //   showAlert("Erreur", "Veuillez remplir tous les champs !");
         //   return;
       // }
        EntityManager em = HibernateUtil.getEntityManager();
        try {
            Utilisateur user = em.createQuery("SELECT u FROM Utilisateur u WHERE u.login = :l AND u.password = :p", Utilisateur.class)
                    .setParameter("l", login)
                    .setParameter("p", password)
                    .getSingleResult();

            System.out.println("Connexion reussie pour :" + user.getLogin());
            chargerPageAcceuil();
        }catch (NoResultException e){
        showAlert("Erreur de connexion","Email ou mot de passe incorrect!");
        } catch (Exception e) {
            e.printStackTrace();
            showAlert("Erreur Systeme","Impossible de contacter la base de donnees .");
        }finally {
            em.close();

        private void chargerPageAcceuil()
            throws IOException{
            Stage stage =(Stage)
                    txtLogin.getScene().getWindow();
            Parent root = FXMLLoader.load(getClass().getResource("/com/example/systeme_gestion_clinique/view/dashboard.fxml"));
            stage.setTitle("Tableau de Bord - Clinique");
            stage.show();
        }
        private void showAlert(String title , String content){
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle(title);
            alert.setHeaderText(null);
            alert.setContentText(null);
            alert.showAndWait();
        }
}*/