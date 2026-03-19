
package com.example.systeme_gestion_clinique.controller;

import com.example.systeme_gestion_clinique.model.*;
import com.example.systeme_gestion_clinique.model.enums.StatutPaiement;
import com.example.systeme_gestion_clinique.service.FactureService;
import com.example.systeme_gestion_clinique.repository.BaseRepository;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.net.URL;
import java.time.LocalDateTime;
import java.util.ResourceBundle;

public class FactureController implements javafx.fxml.Initializable {
    @FXML
    private TextField txtMontant;

    @FXML private ComboBox<String> comboModeReglement;

    /**
     * @param location
     * @param resource
     */
@Override
    public void initialize(URL location, ResourceBundle resource) {
        ObservableList<String> modes = FXCollections.observableArrayList(
                "Espèces",
                "Carte Bancaire",
                "Chèque",
                "Orange Money / Wave"
        );

        comboModeReglement.setItems(modes);
    }



        private Consultation consultationReference; // Reçue depuis ConsultationController
        private FactureService servicePDF = new FactureService();

        // Méthode pour recevoir la consultation
        public void setConsultation (Consultation c){
            this.consultationReference = c;
        }

    @FXML
    public void handleFacturer() {
        if (txtMontant.getText().isEmpty() || comboModeReglement.getValue() == null) {
            new Alert(Alert.AlertType.WARNING, "Veuillez remplir tous les champs").show();
            return;
        }

        Facture f = new Facture();
        f.setConsultation(consultationReference);
        f.setMontant(Double.parseDouble(txtMontant.getText()));
        f.setModePaiement(comboModeReglement.getValue());
        f.setDateFacture(LocalDateTime.now());
        f.setStatut(StatutPaiement.PAYE);

        new BaseRepository<>(Facture.class).save(f);
        servicePDF.genererFacturePDF(f);

        new Alert(Alert.AlertType.INFORMATION, "Facture payée et PDF généré !").show();

        // Fermer la fenêtre
        ((Stage) txtMontant.getScene().getWindow()).close();
    }
    @FXML
    private void handleValiderPaiement(){
        String choisir =comboModeReglement.getValue();
        if(choisir == null){
            new Alert(Alert.AlertType.WARNING, "Veuillez choisir un mode de règlement !").show();
            return;
        }

        System.out.println("Paiement validé par : " + choisir);
        // Ici tu ajoutes ton code pour générer le PDF
    }
    }

