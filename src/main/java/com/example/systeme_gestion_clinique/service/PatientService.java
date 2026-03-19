package com.example.systeme_gestion_clinique.service;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import com.example.systeme_gestion_clinique.model.Patient;

import java.util.List;

public class PatientService {

    private EntityManagerFactory emf = Persistence.createEntityManagerFactory("cliniquepu");

    public void ajouterPatient(Patient patient) {
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        em.persist(patient);
        em.getTransaction().commit();
        em.close();
    }

    public void modifierPatient(Patient patient) {
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        em.merge(patient);
        em.getTransaction().commit();
        em.close();
    }

    public void supprimerPatient(Long id) {
        EntityManager em = emf.createEntityManager();
        Patient patient = em.find(Patient.class, id);
        if (patient != null) {
            em.getTransaction().begin();
            em.remove(patient);
            em.getTransaction().commit();
        }
        em.close();
    }

    public List<Patient> listerPatients() {
        EntityManager em = emf.createEntityManager();
        List<Patient> patients = em.createQuery("SELECT p FROM Patient p", Patient.class)
                .getResultList();
        em.close();
        return patients;
    }

    public List<Patient> rechercherPatients(String keyword) {
        EntityManager em = emf.createEntityManager();
        List<Patient> patients = em.createQuery(
                        "SELECT p FROM Patient p WHERE LOWER(p.nom) LIKE :kw OR LOWER(p.prenom) LIKE :kw",
                        Patient.class)
                .setParameter("kw", "%" + keyword.toLowerCase() + "%")
                .getResultList();
        em.close();
        return patients;
    }
}
