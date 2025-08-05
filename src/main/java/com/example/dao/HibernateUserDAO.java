package com.example.dao;

import com.example.model.User;
import com.example.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.query.Query;

import java.util.List;
import java.util.Optional;

public class HibernateUserDAO extends HibernateGenericDAO<User, Long> {

  public Optional<User> findByEmail(String email) {
    try (Session session = HibernateUtil.getSessionFactory().openSession()) {
      Query<User> query = session.createQuery(
          "FROM User u WHERE u.email = :email", User.class);
      query.setParameter("email", email);
      return query.uniqueResultOptional();
    } catch (Exception e) {
      throw new RuntimeException("Error finding user by email: " + e.getMessage(), e);
    }
  }

  public List<User> findByNameContaining(String name) {
    try (Session session = HibernateUtil.getSessionFactory().openSession()) {
      Query<User> query = session.createQuery(
          "FROM User u WHERE u.name LIKE :name", User.class);
      query.setParameter("name", "%" + name + "%");
      return query.list();
    } catch (Exception e) {
      throw new RuntimeException("Error finding users by name: " + e.getMessage(), e);
    }
  }

  public boolean existsByEmail(String email) {
    try (Session session = HibernateUtil.getSessionFactory().openSession()) {
      Query<Long> query = session.createQuery(
          "SELECT COUNT(*) FROM User u WHERE u.email = :email", Long.class);
      query.setParameter("email", email);
      return query.uniqueResult() > 0;
    } catch (Exception e) {
      throw new RuntimeException("Error checking if user exists by email: " + e.getMessage(), e);
    }
  }

  public List<User> findAllOrderByName() {
    try (Session session = HibernateUtil.getSessionFactory().openSession()) {
      Query<User> query = session.createQuery(
          "FROM User u ORDER BY u.name", User.class);
      return query.list();
    } catch (Exception e) {
      throw new RuntimeException("Error finding users ordered by name: " + e.getMessage(), e);
    }
  }

  public List<User> findAllOrderByEmail() {
    try (Session session = HibernateUtil.getSessionFactory().openSession()) {
      Query<User> query = session.createQuery(
          "FROM User u ORDER BY u.email", User.class);
      return query.list();
    } catch (Exception e) {
      throw new RuntimeException("Error finding users ordered by email: " + e.getMessage(), e);
    }
  }

  public Optional<User> authenticateUser(String email, String password) {
    try (Session session = HibernateUtil.getSessionFactory().openSession()) {
      Query<User> query = session.createQuery(
          "FROM User u WHERE u.email = :email AND u.password = :password", User.class);
      query.setParameter("email", email);
      query.setParameter("password", password);
      return query.uniqueResultOptional();
    } catch (Exception e) {
      throw new RuntimeException("Error authenticating user: " + e.getMessage(), e);
    }
  }
}
