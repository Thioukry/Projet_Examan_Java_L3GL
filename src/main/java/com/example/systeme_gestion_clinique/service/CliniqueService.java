package com.example.systeme_gestion_clinique.service;
import com.example.systeme_gestion_clinique.model.*;
import com.example.systeme_gestion_clinique.model.enums.StatutPaiement;
import com.example.systeme_gestion_clinique.repository.BaseRepository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Persistence;

public class CliniqueService {
        private BaseRepository<RendezVous> rdvRepo = new BaseRepository<>(RendezVous.class);
        private BaseRepository<Facture> factureRepo = new BaseRepository<>(Facture.class);

        // Validation RDV sans doublons pour le médecin
        public boolean programmerRDV(RendezVous rdv) {
            EntityManager em = Persistence.createEntityManagerFactory("cliniquepu").createEntityManager();
            Long count = em.createQuery("SELECT COUNT(r) FROM RendezVous r WHERE r.medecin = :m AND r.dateHeure = :d", Long.class)
                    .setParameter("m", rdv.getClass())
                    .setParameter("d", rdv.getClass())
                    .getSingleResult();
            if (count > 0) return false;
            rdvRepo.save(rdv);
            return true;
        }

        // Création de facture automatique
        public void creerFacture(Consultation c, double montant, String mode) {
            Facture f = new Facture();
            f.setConsultation(c);
            f.setMontant(montant);
            f.setModePaiement(mode);
            f.setStatut(StatutPaiement.valueOf("PAYE"));
            factureRepo.save(f);
        }
    }


