package com.practica.natacion.dao;

import com.practica.natacion.model.Nadador;
import com.practica.natacion.persistence.JpaUtil;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import java.util.List;

/**
 * Acceso a datos de Nadador con JPA/Hibernate.
 */
public class NadadorDao {

    public List<Nadador> listar() {
        EntityManager em = JpaUtil.crearEntityManager();
        try {
            return em.createQuery("select n from Nadador n order by n.apellido", Nadador.class)
                    .getResultList();
        } finally {
            em.close();
        }
    }

    public Nadador buscarPorId(Long id) {
        EntityManager em = JpaUtil.crearEntityManager();
        try {
            return em.find(Nadador.class, id);
        } finally {
            em.close();
        }
    }

    public List<Nadador> buscarPorClub(String club) {
        EntityManager em = JpaUtil.crearEntityManager();
        try {
            return em.createQuery("select n from Nadador n where n.club = :club order by n.apellido", Nadador.class)
                    .setParameter("club", club)
                    .getResultList();
        } finally {
            em.close();
        }
    }

    public Nadador guardar(Nadador nadador) {
        EntityManager em = JpaUtil.crearEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            em.persist(nadador);
            tx.commit();
            return nadador;
        } catch (RuntimeException e) {
            if (tx.isActive()) {
                tx.rollback();
            }
            throw e;
        } finally {
            em.close();
        }
    }

    public Nadador actualizar(Long id, Nadador datos) {
        EntityManager em = JpaUtil.crearEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
             Nadador nadador = em.find(Nadador.class, id);
            if (nadador == null) {
                tx.rollback();
                return null;
            }
            datos.setId(id);    
            Nadador actualizado = em.merge(datos);
            tx.commit();
            return actualizado;
        } catch (RuntimeException e) {
            if (tx.isActive()) {
                tx.rollback();
            }
            throw e;
        } finally {
            em.close();
        }
    }

    public boolean eliminar(Long id) {
        EntityManager em = JpaUtil.crearEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            Nadador nadador = em.find(Nadador.class, id);
            if (nadador == null) {
                tx.rollback();
                return false;
            }
            em.remove(nadador);
            tx.commit();
            return true;
        } catch (RuntimeException e) {
            if (tx.isActive()) {
                tx.rollback();
            }
            throw e;
        } finally {
            em.close();

        }
    }

    // EJERCICIO (Paso 2): añade actualizar(Nadador) con em.merge(...) y eliminar(Long id).
}
