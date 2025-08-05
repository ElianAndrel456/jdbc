package com.example.dao;

import com.example.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.lang.reflect.ParameterizedType;
import java.util.List;
import java.util.Optional;

public abstract class HibernateGenericDAO<T, ID> {

  private final Class<T> entityClass;

  @SuppressWarnings("unchecked")
  public HibernateGenericDAO() {
    this.entityClass = (Class<T>) ((ParameterizedType) getClass()
        .getGenericSuperclass()).getActualTypeArguments()[0];
  }

  public T save(T entity) {
    Transaction transaction = null;
    try (Session session = HibernateUtil.getSessionFactory().openSession()) {
      transaction = session.beginTransaction();
      session.persist(entity);
      transaction.commit();
      return entity;
    } catch (Exception e) {
      if (transaction != null) {
        transaction.rollback();
      }
      throw new RuntimeException("Error saving entity: " + e.getMessage(), e);
    }
  }

  public T update(T entity) {
    Transaction transaction = null;
    try (Session session = HibernateUtil.getSessionFactory().openSession()) {
      transaction = session.beginTransaction();
      session.merge(entity);
      transaction.commit();
      return entity;
    } catch (Exception e) {
      if (transaction != null) {
        transaction.rollback();
      }
      throw new RuntimeException("Error updating entity: " + e.getMessage(), e);
    }
  }

  public Optional<T> findById(ID id) {
    try (Session session = HibernateUtil.getSessionFactory().openSession()) {
      T entity = session.get(entityClass, id);
      return Optional.ofNullable(entity);
    } catch (Exception e) {
      throw new RuntimeException("Error finding entity by id: " + e.getMessage(), e);
    }
  }

  public List<T> findAll() {
    try (Session session = HibernateUtil.getSessionFactory().openSession()) {
      Query<T> query = session.createQuery("FROM " + entityClass.getSimpleName(), entityClass);
      return query.list();
    } catch (Exception e) {
      throw new RuntimeException("Error finding all entities: " + e.getMessage(), e);
    }
  }

  public void delete(T entity) {
    Transaction transaction = null;
    try (Session session = HibernateUtil.getSessionFactory().openSession()) {
      transaction = session.beginTransaction();
      session.remove(entity);
      transaction.commit();
    } catch (Exception e) {
      if (transaction != null) {
        transaction.rollback();
      }
      throw new RuntimeException("Error deleting entity: " + e.getMessage(), e);
    }
  }

  public void deleteById(ID id) {
    Transaction transaction = null;
    try (Session session = HibernateUtil.getSessionFactory().openSession()) {
      transaction = session.beginTransaction();
      T entity = session.get(entityClass, id);
      if (entity != null) {
        session.remove(entity);
      }
      transaction.commit();
    } catch (Exception e) {
      if (transaction != null) {
        transaction.rollback();
      }
      throw new RuntimeException("Error deleting entity by id: " + e.getMessage(), e);
    }
  }

  public long count() {
    try (Session session = HibernateUtil.getSessionFactory().openSession()) {
      Query<Long> query = session.createQuery("SELECT COUNT(*) FROM " + entityClass.getSimpleName(), Long.class);
      return query.uniqueResult();
    } catch (Exception e) {
      throw new RuntimeException("Error counting entities: " + e.getMessage(), e);
    }
  }

  protected Session getCurrentSession() {
    return HibernateUtil.getSessionFactory().getCurrentSession();
  }
}
