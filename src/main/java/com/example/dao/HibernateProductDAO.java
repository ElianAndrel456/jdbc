package com.example.dao;

import com.example.model.Product;
import com.example.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.query.Query;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

public class HibernateProductDAO extends HibernateGenericDAO<Product, Long> {

  public List<Product> findByCategory(String category) {
    try (Session session = HibernateUtil.getSessionFactory().openSession()) {
      Query<Product> query = session.createQuery(
          "FROM Product p WHERE p.category = :category", Product.class);
      query.setParameter("category", category);
      return query.list();
    } catch (Exception e) {
      throw new RuntimeException("Error finding products by category: " + e.getMessage(), e);
    }
  }

  public List<Product> findByPriceRange(BigDecimal minPrice, BigDecimal maxPrice) {
    try (Session session = HibernateUtil.getSessionFactory().openSession()) {
      Query<Product> query = session.createQuery(
          "FROM Product p WHERE p.price BETWEEN :minPrice AND :maxPrice", Product.class);
      query.setParameter("minPrice", minPrice);
      query.setParameter("maxPrice", maxPrice);
      return query.list();
    } catch (Exception e) {
      throw new RuntimeException("Error finding products by price range: " + e.getMessage(), e);
    }
  }

  public List<Product> findByNameContaining(String name) {
    try (Session session = HibernateUtil.getSessionFactory().openSession()) {
      Query<Product> query = session.createQuery(
          "FROM Product p WHERE p.name LIKE :name", Product.class);
      query.setParameter("name", "%" + name + "%");
      return query.list();
    } catch (Exception e) {
      throw new RuntimeException("Error finding products by name: " + e.getMessage(), e);
    }
  }

  public List<Product> findLowStockProducts(int threshold) {
    try (Session session = HibernateUtil.getSessionFactory().openSession()) {
      Query<Product> query = session.createQuery(
          "FROM Product p WHERE p.stock <= :threshold", Product.class);
      query.setParameter("threshold", threshold);
      return query.list();
    } catch (Exception e) {
      throw new RuntimeException("Error finding low stock products: " + e.getMessage(), e);
    }
  }

  public Optional<Product> findByName(String name) {
    try (Session session = HibernateUtil.getSessionFactory().openSession()) {
      Query<Product> query = session.createQuery(
          "FROM Product p WHERE p.name = :name", Product.class);
      query.setParameter("name", name);
      return query.uniqueResultOptional();
    } catch (Exception e) {
      throw new RuntimeException("Error finding product by name: " + e.getMessage(), e);
    }
  }

  public List<Product> findAllOrderByName() {
    try (Session session = HibernateUtil.getSessionFactory().openSession()) {
      Query<Product> query = session.createQuery(
          "FROM Product p ORDER BY p.name", Product.class);
      return query.list();
    } catch (Exception e) {
      throw new RuntimeException("Error finding products ordered by name: " + e.getMessage(), e);
    }
  }

  public List<Product> findAllOrderByPrice() {
    try (Session session = HibernateUtil.getSessionFactory().openSession()) {
      Query<Product> query = session.createQuery(
          "FROM Product p ORDER BY p.price", Product.class);
      return query.list();
    } catch (Exception e) {
      throw new RuntimeException("Error finding products ordered by price: " + e.getMessage(), e);
    }
  }
}
