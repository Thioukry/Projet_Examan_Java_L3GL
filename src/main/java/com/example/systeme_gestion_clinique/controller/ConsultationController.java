package com.example.systeme_gestion_clinique.controller;
import com.example.systeme_gestion_clinique.model.Consultation;
import com.example.systeme_gestion_clinique.model.enums.StatutRendezVous;
import com.example.systeme_gestion_clinique.repository.BaseRepository;
import com.example.systeme_gestion_clinique.controller.RendezVousController;
import com.example.systeme_gestion_clinique.model.RendezVous;
import com.example.systeme_gestion_clinique.model.Patient;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;
import java.io.IOException;
import java.time.LocalDateTime;
public class ConsultationController {
    @FXML private ComboBox<Patient> comboPatients;
    @FXML
    private TextArea txtDiagnostic, txtPrescription;
    @FXML
    private Label lblPatient;

   private BaseRepository<Patient> patientRepo =new BaseRepository<>(Patient.class);
    private BaseRepository<Consultation> repo = new BaseRepository<>(Consultation.class);
    private RendezVous rdvActuel;


    public void setRdvActuel(RendezVous rdv) {
           this.rdvActuel = rdv;
        if (rdv != null && rdv.getPatient() != null) {
            System.out.println("RDV bien reçu pour le patient : " + rdv.getPatient().getNom());
        }

    }

        @FXML
        public void initialize() {
            chargerListePatients();
            comboPatients.getSelectionModel().selectedItemProperty().addListener((obs, oldVal, newVal) -> {
                if (newVal != null) {
                    lblPatient.setText("Consultation pour : " + newVal.getPrenom() + " " + newVal.getNom());
                }
            });
        }

        private void chargerListePatients() {
            ObservableList<Patient> patients = FXCollections.observableArrayList(patientRepo.findAll());
            comboPatients.setItems(patients);
        }

    @FXML
    private void handleSaveConsultation() {
        if (rdvActuel == null) {
            System.out.println("Erreur : aucun rendez-vous n'a ete transmis a ce controlleur");
            return;
        }
    }

    @FXML
    public void terminerEtFacturer() {
        Patient selectedPatient = comboPatients.getSelectionModel().getSelectedItem();

        if (selectedPatient == null) {
            new Alert(Alert.AlertType.WARNING, "Veuillez sélectionner un patient !").show();
            return;
        }
        if (rdvActuel == null) {
            new
                    Alert(Alert.AlertType.WARNING, "Erreur : Aucun rendez-vous n'est selectionne pour cette consultation.").show();
            return;
        }
        if (txtDiagnostic.getText().trim().isEmpty() || txtPrescription.getText().trim().isEmpty()) {
            new
                    Alert(Alert.AlertType.WARNING, "Veuillez remplir le diagnostic et la prescription avant de terminer.").show();
            return;
        }
        try {
            Consultation cons = new Consultation();
            cons.setRendezVous(rdvActuel);
            cons.setPatient(rdvActuel.getPatient());
            cons.setMedecin(rdvActuel.getMedecin());
            cons.setDiagnostic(txtDiagnostic.getText());
            cons.setPrescription(txtPrescription.getText());
            cons.setDateConsultation(LocalDateTime.now());
            repo.save(cons);
            rdvActuel.setStatut(StatutRendezVous.TERMINE);
            new BaseRepository<>(RendezVous.class).update(rdvActuel);
            ouvrirFacturation(cons);
            ((Stage) txtDiagnostic.getScene().getWindow()).close();

        } catch (Exception e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Erreur lors de la sauvegarde : " + e.getMessage()).show();
        }
    }

    private void ouvrirFacturation(Consultation c) throws Exception {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/systeme_gestion_clinique/view/consultation.fxml"));
            Scene scene = new Scene(loader.load());
            FactureController controller;
            controller = loader.getController();
            controller.setConsultation(c);

            Stage stage = new Stage();
            stage.setTitle("Émission de la Facture -Patient: "+c.getPatient().getNom());
            stage.setScene(scene);
            stage.show();
        } catch (IOException e) {
            new Alert(Alert.AlertType.ERROR , "Impossible de charger la vue de facture :"+e.getMessage()).show();

        }
    }

    public void setRdvActuel() {
    }
}