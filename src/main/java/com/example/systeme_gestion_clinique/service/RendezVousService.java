
package com.example.systeme_gestion_clinique.service;

import com.example.systeme_gestion_clinique.model.RendezVous;
import com.example.systeme_gestion_clinique.util.HibernateUtil;
import jakarta.persistence.EntityManager;
import java.time.LocalDateTime;
import java.util.List;

public class RendezVousService {

    public boolean estDisponible(Long medecinId, LocalDateTime dateHeure) {
        EntityManager em = HibernateUtil.getEntityManager();
        try {
            // On vérifie s'il existe un RDV PROGRAMMÉ pour ce médecin à cette heure exacte
            Long count = em.createQuery(
                            "SELECT COUNT(r) FROM RendezVous r " +
                                    "WHERE r.medecin.id = :mId " +
                                    "AND r.dateHeure = :dt " +
                                    "AND r.statut = 'PROGRAMME'", Long.class)
                    .setParameter("mId", medecinId)
                    .setParameter("dt", dateHeure)
                    .getSingleResult();

            return count == 0;
        } finally {
            em.close();
        }
    }

    public List<RendezVous> getRendezVousDuJour() {
        EntityManager em = HibernateUtil.getEntityManager();
        LocalDateTime start = LocalDateTime.now().withHour(0).withMinute(0);
        LocalDateTime end = LocalDateTime.now().withHour(23).withMinute(59);

        return em.createQuery("FROM RendezVous WHERE dateHeure BETWEEN :s AND :e", RendezVous.class)
                .setParameter("s", start)
                .setParameter("e", end)
                .getResultList();
    }
}