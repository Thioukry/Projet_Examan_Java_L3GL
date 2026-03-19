package com.example.systeme_gestion_clinique.service;
import com.example.systeme_gestion_clinique.model.Medecin;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

import java.util.List;

import static com.itextpdf.kernel.pdf.PdfName.a;

public class MedecinService {

    private EntityManagerFactory emf = Persistence.createEntityManagerFactory("cliniquepu");

    public void ajouterMedecin() {
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        em.persist(a);
        em.getTransaction().commit();
        em.close();
    }

    public void modifierMedecin() {
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        em.merge(a);
        em.getTransaction().commit();
        em.close();
    }

    public void supprimerMedecin(Long id) {
        EntityManager em = emf.createEntityManager();
        Medecin medecin = em.find(Medecin.class, id);
        if (medecin != null) {
            em.getTransaction().begin();
            em.remove(medecin);
            em.getTransaction().commit();
        }
        em.close();
    }

    public List<Medecin> listerMedecins() {
        EntityManager em = emf.createEntityManager();
        List<Medecin> medecins = em.createQuery("SELECT m FROM Medecin m", Medecin.class)
                .getResultList();
        em.close();
        return medecins;
    }
}