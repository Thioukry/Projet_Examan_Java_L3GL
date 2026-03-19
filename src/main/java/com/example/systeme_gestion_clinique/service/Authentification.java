package com.example.systeme_gestion_clinique.service;


    import com.example.systeme_gestion_clinique.model.Utilisateur;
    import com.example.systeme_gestion_clinique.repository.BaseRepository;
    import com.example.systeme_gestion_clinique.util.SessionUtilisateur;
    import org.mindrot.jbcrypt.BCrypt;

    public class Authentification {
        private BaseRepository<Utilisateur> userRepo = new BaseRepository<>(Utilisateur.class);

        public boolean login(String login, String password) {
            // Logique simplifiée : trouver l'utilisateur par login
            Utilisateur user = new Utilisateur(); // Rechercher l'utilisateur dans userRepo


            if (user != null && BCrypt.checkpw(password, (String) user.getPassword())) {
                SessionUtilisateur.id = user.getId();
                SessionUtilisateur.nom = user.getNom();
                SessionUtilisateur.role = user.getRole();
                return true;
            }
            return false;
        }
    }


