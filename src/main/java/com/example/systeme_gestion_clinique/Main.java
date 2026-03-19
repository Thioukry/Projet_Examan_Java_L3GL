package com.example.systeme_gestion_clinique;
import com.example.systeme_gestion_clinique.model.Patient;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

    import java.util.List;

public class Main {
    static void main(String[] args) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("cliniquepu");
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            Patient p = new Patient();
            p.setNom("Diop");
            p.setPrenom("Moussa");
            p.setTelephone("771861929");
            em.persist(p);
            em.getTransaction().commit();

            System.out.println("Felicitations ! Le patient a ete enregistre avec succes .");
            System.out.println("\n....RECHERCHE DANS LA BASE DE DONEES....");


            List<Patient> liste =  em.createQuery("SELECT p FROM Patient p", Patient.class).getResultList();
            System.out.println("....LISTE DES PATIENTS....");
            if ( liste.isEmpty()) {
                System.out.println("la base de donnees est vide.");
            }
            else{
                for (Patient patient : liste) {
                    System.out.println("ID: " + p.getId() + "| Nom: " + p.getNom() + " | Prenom: " + p.getPrenom());
                }
            }
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            System.out.println("Erreur lors de l'operation :"+e.getMessage());
            e.printStackTrace();
        } finally {
            em.close();
            emf.close();
        }
    }
}
