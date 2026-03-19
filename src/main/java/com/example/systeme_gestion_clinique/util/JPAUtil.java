package com.example.systeme_gestion_clinique.util;

import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

import jakarta.persistence.EntityManager;

public class JPAUtil {

        private static final EntityManagerFactory emf =
                Persistence.createEntityManagerFactory("cliniquepu");



    public static EntityManagerFactory getEntityManagerFactory() {

        return emf;
    }
}

