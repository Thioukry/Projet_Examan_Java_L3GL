package com.example.systeme_gestion_clinique.model;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "consultations")
public class Consultation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "patient_id")
    private Patient patient;

    @ManyToOne
    private Utilisateur medecin;

    @OneToOne
    private RendezVous rendezVous;
     @Lob
    private String diagnostic;
     @Lob
    private String observations;
     @Lob
    private String prescription;
    private LocalDateTime dateConsultation;
}


