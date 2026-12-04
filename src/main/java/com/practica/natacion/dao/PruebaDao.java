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
public class PruebaDao {

    public List<Prueba> listar() {
        EntityManager em = JpaUtil.crearEntityManager();
        try {
            return em.createQuery("select p from Prueba p order by p.estilo", Prueba.class)
                    .getResultList();
        } finally {
            em.close();
        }
    }

    public Prueba buscarPorId(Long id) {
        EntityManager em = JpaUtil.crearEntityManager();
        try {
            return em.find(Prueba.class, id);
        } finally {
            em.close();
        }
    }

    public Prueba guardar(Prueba prueba) {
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
