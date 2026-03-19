package com.example.systeme_gestion_clinique.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "medecins")
public class Medecin {
    @Id
    @GeneratedValue(strategy =  GenerationType.IDENTITY)
    private Long id;
    private String nom;
    private String prenom;
    private String specialite;
    private String telephone;
    private String email;
}
