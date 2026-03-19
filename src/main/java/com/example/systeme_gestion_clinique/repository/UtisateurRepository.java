package com.example.systeme_gestion_clinique.repository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;
import com.example.systeme_gestion_clinique.model.Utilisateur;
import com.example.systeme_gestion_clinique.util.JPAUtil;

public class UtisateurRepository {

        public Utilisateur findByLogin(String login) {
            EntityManager em = JPAUtil.getEntityManagerFactory().createEntityManager();
            try {
                return em.createQuery("SELECT u FROM Utilisateur u WHERE u.login = :login", Utilisateur.class)
                        .setParameter("login", login)
                        .getSingleResult();
            } catch (NoResultException e) {
                return null; // Utilisateur non trouvé
            } finally {
                em.close();
            }
        }

        public void save(Utilisateur user) {
            EntityManager em = JPAUtil.getEntityManagerFactory().createEntityManager();
            em.getTransaction().begin();
            em.persist(user);
            em.getTransaction().commit();
            em.close();
        }
    }



