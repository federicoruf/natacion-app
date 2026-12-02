package com.practica.natacion.persistence;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

/** Crea una sola EntityManagerFactory para toda la aplicación. */
public final class JpaUtil {

    private static volatile EntityManagerFactory emf;

    private JpaUtil() {
    }

    public static EntityManager crearEntityManager() {
        if (emf == null) {
            synchronized (JpaUtil.class) {
                if (emf == null) {
                    emf = Persistence.createEntityManagerFactory("natacionPU");
                }
            }
        }
        return emf.createEntityManager();
    }
}
