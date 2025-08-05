package com.example;

import com.example.dao.HibernateProductDAO;
import com.example.dao.HibernateUserDAO;
import com.example.model.Product;
import com.example.model.User;
import com.example.util.HibernateUtil;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

public class Main {

    public static void main(String[] args) {
        System.out.println("Hibernate Integration Demo");

        // Initialize DAOs
        HibernateProductDAO productDAO = new HibernateProductDAO();
        HibernateUserDAO userDAO = new HibernateUserDAO();

        try {
            // Demo User Operations
            System.out.println("\n=== User Operations ===");

            // Create users
            User user1 = new User("Juan Pérez", "juan@example.com", "password123");
            User user2 = new User("María García", "maria@example.com", "password456");

            userDAO.save(user1);
            userDAO.save(user2);
            System.out.println("Users saved successfully!");

            // Find all users
            List<User> allUsers = userDAO.findAll();
            System.out.println("Total users: " + allUsers.size());
            allUsers.forEach(user -> System.out.println("- " + user.getName() + " (" + user.getEmail() + ")"));

            // Find user by email
            Optional<User> foundUser = userDAO.findByEmail("juan@example.com");
            if (foundUser.isPresent()) {
                System.out.println("Found user: " + foundUser.get().getName());
            }

            // Demo Product Operations
            System.out.println("\n=== Product Operations ===");

            // Create products
            Product product1 = new Product("Laptop Dell", "High-performance laptop", new BigDecimal("1299.99"), 10,
                    "Electronics");
            Product product2 = new Product("Mouse Logitech", "Wireless mouse", new BigDecimal("29.99"), 50,
                    "Electronics");
            Product product3 = new Product("Coffee Mug", "Ceramic coffee mug", new BigDecimal("9.99"), 100, "Home");

            productDAO.save(product1);
            productDAO.save(product2);
            productDAO.save(product3);
            System.out.println("Products saved successfully!");

            // Find all products
            List<Product> allProducts = productDAO.findAll();
            System.out.println("Total products: " + allProducts.size());
            allProducts.forEach(product -> System.out.println(
                    "- " + product.getName() + " - $" + product.getPrice() + " (Stock: " + product.getStock() + ")"));

            // Find products by category
            List<Product> electronics = productDAO.findByCategory("Electronics");
            System.out.println("\nElectronics products: " + electronics.size());
            electronics.forEach(product -> System.out.println("- " + product.getName()));

            // Find products by price range
            List<Product> affordableProducts = productDAO.findByPriceRange(new BigDecimal("0"), new BigDecimal("50"));
            System.out.println("\nAffordable products (under $50): " + affordableProducts.size());

            // Update a product
            if (!allProducts.isEmpty()) {
                Product productToUpdate = allProducts.get(0);
                productToUpdate.setStock(productToUpdate.getStock() - 1);
                productDAO.update(productToUpdate);
                System.out.println("Updated product stock for: " + productToUpdate.getName());
            }

            // Count entities
            System.out.println("\nEntity counts:");
            System.out.println("Users: " + userDAO.count());
            System.out.println("Products: " + productDAO.count());

        } catch (Exception e) {
            System.err.println("Error during demo: " + e.getMessage());
            e.printStackTrace();
        } finally {
            // Shutdown Hibernate
            HibernateUtil.shutdown();
            System.out.println("\nHibernate shutdown completed.");
        }
    }
}
