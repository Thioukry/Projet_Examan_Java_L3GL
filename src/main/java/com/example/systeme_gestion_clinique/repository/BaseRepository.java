package com.example.systeme_gestion_clinique.repository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import java.util.List;

    public class BaseRepository<T> {
        private static final EntityManagerFactory emf = Persistence.createEntityManagerFactory("cliniquepu");
        private final Class<T> type;

        public BaseRepository(Class<T> type) {
            this.type = type;
        }

        public void save(T entity) {
            EntityManager em = emf.createEntityManager();
            em.getTransaction().begin();
            em.persist(entity);
            em.getTransaction().commit();
            em.close();
        }

        public List<T> findAll() {
            EntityManager em = emf.createEntityManager();
            List<T> list = em.createQuery("from " + type.getName(), type).getResultList();
            em.close();
            return list;
        }
        public void update(T entity) {
            EntityManager em = emf.createEntityManager();
            em.getTransaction().begin();
            em.merge(entity);
            em.getTransaction().commit();
            em.close();
        }
        public void delete(Long id) {
            EntityManager em = emf.createEntityManager();
            em.getTransaction().begin();
            T entity = em.find(type, id);
            if (entity != null) em.remove(entity);
            em.getTransaction().commit();
            em.close();
        }

        // Ajoutez ici update() et delete() sur le même modèle
    }


