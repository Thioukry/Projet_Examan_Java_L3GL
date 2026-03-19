package com.example.systeme_gestion_clinique.model;

import com.example.systeme_gestion_clinique.model.enums.StatutRendezVous;
import jakarta.persistence.*;
import com.example.systeme_gestion_clinique.model.Patient;
import com.example.systeme_gestion_clinique.model.RendezVous;
import lombok.Data;

import java.time.LocalDateTime;
import java.time.LocalTime;
@Data
@Entity
@Table(name = "rendezvous")
public class RendezVous {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDateTime dateHeure;

    @Enumerated(EnumType.STRING)
    private StatutRendezVous statut;

    @ManyToOne
    private Patient patient;

    @ManyToOne
    private Utilisateur medecin;

    public static RendezVous selectionne;

}


