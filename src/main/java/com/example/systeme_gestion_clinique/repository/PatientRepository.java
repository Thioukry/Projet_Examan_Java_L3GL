package com.example.systeme_gestion_clinique.repository;

import com.example.systeme_gestion_clinique.model.Patient;
import jakarta.persistence.EntityManager;
import com.example.systeme_gestion_clinique.util.JPAUtil;
import java.util.List;

    public class PatientRepository {

        // AJOUTER ou MODIFIER (JPA fait la différence avec l'ID)
        public void save(Patient patient) {
            EntityManager em = JPAUtil.getEntityManagerFactory().createEntityManager();
            try {
                em.getTransaction().begin();
                if (patient.getId() == null) {
                    em.persist(patient); // Nouveau
                } else {
                    em.merge(patient);   // Mise à jour
                }
                em.getTransaction().commit();
            } finally {
                em.close();
            }
        }

        // SUPPRIMER
        public void delete(Long id) {
            EntityManager em = JPAUtil.getEntityManagerFactory().createEntityManager();
            try {
                em.getTransaction().begin();
               Patient p = em.find(Patient.class, id);

                if (p != null) em.remove(p);
                em.getTransaction().commit();
            } finally {
                em.close();
            }
        }

        // RECHERCHER TOUS LES PATIENTS
        public List<Patient> findAll() {
            EntityManager em = JPAUtil.getEntityManagerFactory().createEntityManager();
            try {
                return em.createQuery("SELECT p FROM Patient p", Patient.class).getResultList();
            } finally {
                em.close();
            }
        }

        // RECHERCHER PAR NOM (Point 3.2 du sujet)
        public List<Patient> findByNom(String nom) {
            EntityManager em = JPAUtil.getEntityManagerFactory().createEntityManager();
            try {
                return em.createQuery("SELECT p FROM Patient p WHERE p.nom LIKE :nom",Patient.class)
                        .setParameter("nom", "%" + nom + "%")
                        .getResultList();
            } finally {
                em.close();
            }
        }
    }


