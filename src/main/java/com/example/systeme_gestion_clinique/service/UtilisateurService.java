package com.example.systeme_gestion_clinique.service;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import com.example.systeme_gestion_clinique.model.enums.Role;
import com.example.systeme_gestion_clinique.model.Utilisateur;
import com.example.systeme_gestion_clinique.service.UtilisateurService;

public class UtilisateurService {

    private EntityManagerFactory emf = Persistence.createEntityManagerFactory("cliniquepu");

    public Utilisateur login(String username, String password) {
        EntityManager em = emf.createEntityManager();
        try {
            Utilisateur user = em.createQuery(
                            "SELECT u FROM Utilisateur u WHERE u.username = :usr AND u.password = :pwd",
                            Utilisateur.class)
                    .setParameter("usr", username)
                    .setParameter("pwd", password) // à remplacer par hash sécurisé
                    .getSingleResult();
            return user;
        } catch (Exception e) {
            return null;
        } finally {
            em.close();
        }
    }

    public void ajouterUtilisateur(Utilisateur u) {
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        em.persist(u);
        em.getTransaction().commit();
        em.close();
    }

    public void modifierUtilisateur(Utilisateur u) {
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        em.merge(u);
        em.getTransaction().commit();
        em.close();
    }

    public void supprimerUtilisateur(Long id) {
        EntityManager em = emf.createEntityManager();
        Utilisateur u = em.find(Utilisateur.class, id);
        if (u != null) {
            em.getTransaction().begin();
            em.remove(u);
            em.getTransaction().commit();
        }
        em.close();
    }
}