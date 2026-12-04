package com.practica.natacion.dao;

import com.practica.natacion.model.Prueba;
import com.practica.natacion.model.Tiempo;
import com.practica.natacion.persistence.JpaUtil;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import java.util.List;

/**
 * Acceso a datos de Tiempo con JPA/Hibernate.
 */
public class TiempoDao {

    public Tiempo guardar(Tiempo tiempo) {
        EntityManager em = JpaUtil.crearEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            em.persist(tiempo);
            tx.commit();
            return tiempo;
        } catch (RuntimeException e) {
            if (tx.isActive()) {
                tx.rollback();
            }
            throw e;
        } finally {
            em.close();
        }
    }

    public List<Tiempo> listarPorPrueba(Long pruebaId) {
        EntityManager em = JpaUtil.crearEntityManager();
        try {
            return em.createQuery("select t from Tiempo t where t.prueba.id = :pruebaId order by t.milisegundos", Tiempo.class)
                    .setParameter("pruebaId", pruebaId)
                    .getResultList();
        } finally {
            em.close();
        }
    }

    public Tiempo buscarMejorTiempoPorId(Long pruebaId) {
        EntityManager em = JpaUtil.crearEntityManager();
        try {
            List<Tiempo> tiempos = em.createQuery("select t from Tiempo t where t.prueba.id = :pruebaId order by t.milisegundos", Tiempo.class)
                    .setParameter("pruebaId", pruebaId)
                    .setMaxResults(1)
                    .getResultList();
            return tiempos.isEmpty() ? null : tiempos.get(0);
        } finally {
            em.close();
        }
    }
}
