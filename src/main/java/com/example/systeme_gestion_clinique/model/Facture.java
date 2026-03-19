package com.example.systeme_gestion_clinique.model;

import com.example.systeme_gestion_clinique.model.enums.StatutPaiement;
import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "factures")
public class Facture {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne
    private Patient patient;
    private LocalDate dateFacture;
    private double montant;
    private String modePaiement;

    @Enumerated(EnumType.STRING)
    private StatutPaiement statut;

    @OneToOne
    private Consultation consultation;

    public void setDateFacture(LocalDateTime now) {
    }
}

