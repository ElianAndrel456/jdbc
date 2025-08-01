package com.example;

import com.example.dao.UserDAO;
import com.example.dao.ProductDAO;
import com.example.model.User;
import com.example.model.Product;
import com.example.util.DatabaseInitializer;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

public class Main {

    public static void main(String[] args) {
        try {
            // Initialize database
            DatabaseInitializer.initializeDatabase();

            // Create DAOs
            UserDAO userDAO = new UserDAO();
            ProductDAO productDAO = new ProductDAO();

            System.out.println("=== CRUD Operations Demo ===\n");

            // Demo User CRUD operations
            demonstrateUserCRUD(userDAO);

            System.out.println("\n" + "=".repeat(50) + "\n");

            // Demo Product CRUD operations
            demonstrateProductCRUD(productDAO);

        } catch (Exception e) {
            System.err.println("Error in main application: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private static void demonstrateUserCRUD(UserDAO userDAO) {
        System.out.println("🔹 USER CRUD OPERATIONS 🔹\n");

        // CREATE - Save new users
        System.out.println("1. Creating users...");
        User user1 = new User("Juan Pérez", "juan@example.com", "password123");
        User user2 = new User("María García", "maria@example.com", "password456");

        user1 = userDAO.save(user1);
        user2 = userDAO.save(user2);

        System.out.println("Created user: " + user1);
        System.out.println("Created user: " + user2);

        // READ - Find by ID
        System.out.println("\n2. Finding user by ID...");
        Optional<User> foundUser = userDAO.findById(user1.getId());
        if (foundUser.isPresent()) {
            System.out.println("Found user: " + foundUser.get());
        }

        // READ - Find all users
        System.out.println("\n3. Finding all users...");
        List<User> allUsers = userDAO.findAll();
        allUsers.forEach(user -> System.out.println("User: " + user));

        // READ - Find by email (custom method)
        System.out.println("\n4. Finding user by email...");
        Optional<User> userByEmail = userDAO.findByEmail("maria@example.com");
        if (userByEmail.isPresent()) {
            System.out.println("Found user by email: " + userByEmail.get());
        }

        // UPDATE
        System.out.println("\n5. Updating user...");
        user1.setName("Juan Carlos Pérez");
        user1.setEmail("juan.carlos@example.com");
        User updatedUser = userDAO.update(user1);
        System.out.println("Updated user: " + updatedUser);

        // DELETE
        System.out.println("\n7. Deleting user...");
        boolean deleted = userDAO.deleteById(user2.getId());
        System.out.println("User deleted: " + deleted);

        // Verify deletion
        System.out.println("\n8. Verifying deletion...");
        List<User> remainingUsers = userDAO.findAll();
        System.out.println("Remaining users count: " + remainingUsers.size());
        remainingUsers.forEach(user -> System.out.println("Remaining user: " + user));
    }

    private static void demonstrateProductCRUD(ProductDAO productDAO) {
        System.out.println("🔹 PRODUCT CRUD OPERATIONS 🔹\n");

        // CREATE - Save new products
        System.out.println("1. Creating products...");
        Product product1 = new Product("Laptop Dell", "High-performance laptop",
                new BigDecimal("1299.99"), 10, "Electronics");
        Product product2 = new Product("Coffee Mug", "Ceramic coffee mug",
                new BigDecimal("15.99"), 50, "Kitchen");
        Product product3 = new Product("Smartphone", "Latest Android smartphone",
                new BigDecimal("799.99"), 25, "Electronics");

        product1 = productDAO.save(product1);
        product2 = productDAO.save(product2);
        product3 = productDAO.save(product3);

        System.out.println("Created product: " + product1);
        System.out.println("Created product: " + product2);
        System.out.println("Created product: " + product3);

        // READ - Find by ID
        System.out.println("\n2. Finding product by ID...");
        Optional<Product> foundProduct = productDAO.findById(product1.getId());
        if (foundProduct.isPresent()) {
            System.out.println("Found product: " + foundProduct.get());
        }

        // READ - Find all products
        System.out.println("\n3. Finding all products...");
        List<Product> allProducts = productDAO.findAll();
        allProducts.forEach(product -> System.out.println("Product: " + product));

        // READ - Find by category (custom method)
        System.out.println("\n4. Finding products by category 'Electronics'...");
        List<Product> electronicProducts = productDAO.findByCategory("Electronics");
        electronicProducts.forEach(product -> System.out.println("Electronic product: " + product));

        // READ - Find by price range (custom method)
        System.out.println("\n5. Finding products in price range $10 - $100...");
        List<Product> affordableProducts = productDAO.findByPriceRange(
                new BigDecimal("10"), new BigDecimal("100"));
        affordableProducts.forEach(product -> System.out.println("Affordable product: " + product));

        // UPDATE
        System.out.println("\n6. Updating product...");
        product1.setPrice(new BigDecimal("1199.99"));
        product1.setStock(15);
        Product updatedProduct = productDAO.update(product1);
        System.out.println("Updated product: " + updatedProduct);

        // DELETE
        System.out.println("\n8. Deleting product...");
        boolean deleted = productDAO.deleteById(product2.getId());
        System.out.println("Product deleted: " + deleted);

        // Verify deletion
        System.out.println("\n9. Verifying deletion...");
        List<Product> remainingProducts = productDAO.findAll();
        System.out.println("Remaining products count: " + remainingProducts.size());
        remainingProducts.forEach(product -> System.out.println("Remaining product: " + product));
    }
}
