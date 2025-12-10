package com.example.dao;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import javax.persistence.TypedQuery;
import java.util.List;

public abstract class AbstractDao_23110101<T> {
    private static final EntityManagerFactory factory = Persistence.createEntityManagerFactory("VideoPU");

    protected EntityManager em = factory.createEntityManager();

    private Class<T> entityClass;

    public AbstractDao_23110101(Class<T> entityClass) {
        this.entityClass = entityClass;
    }

    public void create(T entity) {
        em.getTransaction().begin();
        em.persist(entity);
        em.getTransaction().commit();
    }

    public void update(T entity) {
        em.getTransaction().begin();
        em.merge(entity);
        em.getTransaction().commit();
    }

    public void delete(Object id) {
        em.getTransaction().begin();
        T entity = em.find(entityClass, id);
        em.remove(entity);
        em.getTransaction().commit();
    }

    public T findById(Object id) {
        return em.find(entityClass, id);
    }

    public List<T> findAll() {
        TypedQuery<T> query = em.createQuery("FROM " + entityClass.getSimpleName(), entityClass);
        return query.getResultList();
    }

    public List<T> findAllWithPagination(int page, int size) {
        TypedQuery<T> query = em.createQuery("FROM " + entityClass.getSimpleName(), entityClass);
        query.setFirstResult((page - 1) * size);
        query.setMaxResults(size);
        return query.getResultList();
    }

    public long count() {
        TypedQuery<Long> query = em.createQuery("SELECT COUNT(e) FROM " + entityClass.getSimpleName() + " e", Long.class);
        return query.getSingleResult();
    }
}