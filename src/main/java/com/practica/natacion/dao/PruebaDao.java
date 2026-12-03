package com.practica.natacion.dao;

import com.practica.natacion.model.Prueba;
import com.practica.natacion.persistence.JpaUtil;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

/** Acceso a datos de Tiempo con JPA/Hibernate. */
public class PruebaDao {
    
    public Prueba guardar(Prueba prueba){
        EntityManager em = JpaUtil.crearEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            em.persist(prueba);
            tx.commit();
            return prueba;
        } catch (RuntimeException e) {
            if (tx.isActive()) {
                tx.rollback();
            }
            throw e;
        } finally {
            em.close();
        }
    }
}
