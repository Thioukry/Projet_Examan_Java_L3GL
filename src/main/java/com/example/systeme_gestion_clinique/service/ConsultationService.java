package com.example.systeme_gestion_clinique.service;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import com.example.systeme_gestion_clinique.model.Consultation;

import java.util.List;

public class ConsultationService {

    private EntityManagerFactory emf = Persistence.createEntityManagerFactory("cliniquepu");

    public void ajouterConsultation(Consultation c) {
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        em.persist(c);
        em.getTransaction().commit();
        em.close();
    }

    public void modifierConsultation(Consultation c) {
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        em.merge(c);
        em.getTransaction().commit();
        em.close();
    }

    public void supprimerConsultation(Long id) {
        EntityManager em = emf.createEntityManager();
        Consultation c = em.find(Consultation.class, id);
        if (c != null) {
            em.getTransaction().begin();
            em.remove(c);
            em.getTransaction().commit();
        }
        em.close();
    }

    public List<Consultation> listerConsultations() {
        EntityManager em = emf.createEntityManager();
        List<Consultation> consultations = em.createQuery("SELECT c FROM Consultation c", Consultation.class)
                .getResultList();
        em.close();
        return consultations;
    }
}