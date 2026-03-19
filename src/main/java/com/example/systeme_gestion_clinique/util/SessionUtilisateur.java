package com.example.systeme_gestion_clinique.util;

import com.example.systeme_gestion_clinique.model.Utilisateur;
import com.example.systeme_gestion_clinique.model.enums.Role;


public class SessionUtilisateur {
    public static String nom;
    public static Long id;
    public static Role role; // ADMIN, MEDECIN, ou RECEPTIONNISTE
    public static String Role;

    // Méthode pour initialiser la session après une connexion réussie
    public static void connecter(Utilisateur user) {
        id = user.getId();
        nom = user.getNom();
        role = user.getRole();
    }

    // Méthode pour vider la session (Déconnexion)
    public static void deconnecter() {
        id = null;
        nom = null;
        role = null;
    }


}



