package com.example.systeme_gestion_clinique.controller;

import com.example.systeme_gestion_clinique.model.*;
import com.example.systeme_gestion_clinique.model.Patient;
import com.example.systeme_gestion_clinique.model.enums.StatutRendezVous;
import com.example.systeme_gestion_clinique.repository.BaseRepository;
import com.example.systeme_gestion_clinique.util.HibernateUtil;
import javafx.beans.property.SimpleStringProperty;
import com.example.systeme_gestion_clinique.controller.ConsultationController;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;
import java.time.LocalDateTime;
import java.util.List;
import java.util.ResourceBundle;

public  class RendezVousController implements javafx.fxml.Initializable {
    @FXML
    private ComboBox<Patient> comboPatient;
    @FXML
    private ComboBox<Utilisateur> comboMedecin;
    @FXML
    private DatePicker datePicker;
    @FXML
    private TextField txtHeure; // Format HH:mm
    @FXML
    private TableView<RendezVous> tableRDV;

    private BaseRepository<RendezVous> repo = new BaseRepository<>(RendezVous.class);
    private BaseRepository<Patient> repoPatient = new BaseRepository<>(Patient.class);
    private BaseRepository<Utilisateur> repoUser = new BaseRepository<>(Utilisateur.class);
   @FXML private TableColumn<RendezVous, String> colDate;
   @FXML private TableColumn<RendezVous,String> colPatient;


    @Override
    public void initialize(URL location, ResourceBundle resources) {
        try {
            List<Patient> patients = repoPatient.findAll();
            List<Utilisateur> medecins = repoUser.findAll();
            if (patients != null) {
                comboPatient.setItems(FXCollections.observableArrayList(patients));
                System.out.println("DEBUG: " + patients.size() + " patients chargés.");
            }

            if (medecins != null) {
                comboMedecin.setItems(FXCollections.observableArrayList(medecins));
                System.out.println("DEBUG: " + medecins.size() + " médecins chargés.");
            }
            colDate.setCellValueFactory(cellData ->
                    new SimpleStringProperty(cellData.getValue().getDateHeure() != null ?
                            cellData.getValue().getDateHeure().toString() : ""));

            colPatient.setCellValueFactory(cellData -> {
                RendezVous r = cellData.getValue();
                String nom = (r.getPatient() != null) ? r.getPatient().getNom() : "Inconnu";
                return new SimpleStringProperty(nom);
            });

            chargerDonnees();

        } catch (Exception e) {
            System.out.println("ERREUR CRITIQUE AU DÉMARRAGE :");
            e.printStackTrace();
        }
    }

    @FXML
    public void planifier() {
        LocalDateTime dt = LocalDateTime.of(datePicker.getValue(), java.time.LocalTime.parse(txtHeure.getText()));
        Utilisateur medecin = comboMedecin.getValue();

        if (isMedecinDisponible(medecin, dt)) {
            RendezVous rdv = new RendezVous();
            rdv.setPatient(comboPatient.getValue());
            rdv.setMedecin(medecin);
            rdv.setDateHeure(dt);
            rdv.setStatut(StatutRendezVous.PROGRAMME);

            repo.save(rdv);
            chargerRDV();
        } else {
            new Alert(Alert.AlertType.ERROR, "Le médecin est déjà occupé à cette heure !").show();
        }
    }

    private boolean isMedecinDisponible(Utilisateur m, LocalDateTime dt) {
        var em = HibernateUtil.getEntityManager();
        Long count = em.createQuery("SELECT COUNT(r) FROM RendezVous r WHERE r.medecin = :m AND r.dateHeure = :dt AND r.statut = 'PROGRAMME'", Long.class)
                .setParameter("m", m).setParameter("dt", dt).getSingleResult();
        em.close();
        return count == 0;
    }

   private void effacerChamps() {
        comboPatient.setValue(null);
        comboMedecin.setValue(null);
        datePicker.setValue(null);
    }

    private void chargerDonnees() {
        List<RendezVous> liste = repo.findAll();
        ObservableList<RendezVous> data = FXCollections.observableArrayList(liste);
        tableRDV.setItems(data);
    }

    private void chargerRDV() {
        tableRDV.setItems(FXCollections.observableArrayList(repo.findAll()));
    }
    @FXML
    private void handleTableClick(javafx.scene.input.MouseEvent event) {
       RendezVous selection = tableRDV.getSelectionModel().getSelectedItem();
        if (selection != null) {
            RendezVous.selectionne = selection;
            System.out.println("RDV sélectionné pour : " + selection.getPatient().getNom());
            if (event.getClickCount() == 2) {
                ouvrirConsultation(); // Appelle votre méthode d'ouverture
            }

        }
    }
    @FXML
    private void handleEnregistrerRDV() {

        System.out.println("Tentative d'enregistrement...");

        try {
            RendezVous rdv = new RendezVous();
            rdv.setPatient(comboPatient.getValue());
            rdv.setMedecin(comboMedecin.getValue());
            rdv.setDateHeure(datePicker.getValue().atStartOfDay());

            repo.save(rdv);
            System.out.println("Enregistré avec succès !");
            chargerDonnees();

        } catch (Exception e) {
            System.out.println("Erreur ici : " + e.getMessage());
            e.printStackTrace();
        }
        System.out.println("Boutton clique !");
    }
    private void configurerAffichageComboBox() {
        comboPatient.setCellFactory(lv -> new ListCell<>() {
            @Override protected void updateItem(Patient item, boolean empty) {
                super.updateItem(item, empty);
                setText(empty ? "" : item.getNom() + " " + item.getPrenom());
            }
        });
        comboPatient.setButtonCell(comboPatient.getCellFactory().call(null));

        comboMedecin.setCellFactory(lv -> new ListCell<>() {
            @Override protected void updateItem(Utilisateur item, boolean empty) {
                super.updateItem(item, empty);
                setText(empty ? "" : "Dr. " + item.getNom());
            }
        });
        comboMedecin.setButtonCell(comboMedecin.getCellFactory().call(null));
    }
    @FXML
    private void ouvrirConsultation() {
        RendezVous selection = tableRDV.getSelectionModel().getSelectedItem();

        if (selection != null) {
            try {
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/systeme_gestion_clinique/view/consultation.fxml"));
                Parent root = loader.load();
                ConsultationController controller = loader.getController();
                controller.setRdvActuel(selection);

                Stage stage = new Stage();
                stage.setScene(new Scene(root));
                stage.setTitle("Consultation Médicale");
                stage.show();
            } catch (IOException e) {
                System.err.println("Erreur de chargement du FXML : " + e.getMessage());
                e.printStackTrace();
            }
        } else {
            System.out.println("Veuillez d'abord sélectionner un rendez-vous dans le tableau !");
            new Alert(Alert.AlertType.WARNING, "Veuillez sélectionner un rendez-vous dans le tableau !").show();
        }
    }
}
