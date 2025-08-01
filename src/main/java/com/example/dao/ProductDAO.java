package com.example.dao;

import com.example.model.Product;
import com.example.config.DatabaseConfig;

import java.math.BigDecimal;
import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class ProductDAO implements GenericDAO<Product, Long> {

    private static final String INSERT_PRODUCT = "INSERT INTO products (name, description, price, stock, category, created_at, updated_at) VALUES (?, ?, ?, ?, ?, ?, ?)";

    private static final String SELECT_PRODUCT_BY_ID = "SELECT id, name, description, price, stock, category, created_at, updated_at FROM products WHERE id = ?";

    private static final String SELECT_ALL_PRODUCTS = "SELECT id, name, description, price, stock, category, created_at, updated_at FROM products";

    private static final String UPDATE_PRODUCT = "UPDATE products SET name = ?, description = ?, price = ?, stock = ?, category = ?, updated_at = ? WHERE id = ?";

    private static final String DELETE_PRODUCT = "DELETE FROM products WHERE id = ?";

    private static final String COUNT_PRODUCT = "SELECT COUNT(*) FROM products WHERE id = ?";

    private static final String SELECT_PRODUCTS_BY_CATEGORY = "SELECT id, name, description, price, stock, category, created_at, updated_at FROM products WHERE category = ?";

    private static final String SELECT_PRODUCTS_BY_PRICE_RANGE = "SELECT id, name, description, price, stock, category, created_at, updated_at FROM products WHERE price BETWEEN ? AND ?";

    @Override
    public Product save(Product product) {
        try (Connection connection = DatabaseConfig.getConnection();
                PreparedStatement statement = connection.prepareStatement(INSERT_PRODUCT,
                        Statement.RETURN_GENERATED_KEYS)) {

            statement.setString(1, product.getName());
            statement.setString(2, product.getDescription());
            statement.setBigDecimal(3, product.getPrice());
            statement.setInt(4, product.getStock());
            statement.setString(5, product.getCategory());
            statement.setTimestamp(6, Timestamp.valueOf(product.getCreatedAt()));
            statement.setTimestamp(7, Timestamp.valueOf(product.getUpdatedAt()));

            int rowsAffected = statement.executeUpdate();

            if (rowsAffected > 0) {
                try (ResultSet generatedKeys = statement.getGeneratedKeys()) {
                    if (generatedKeys.next()) {
                        product.setId(generatedKeys.getLong(1));
                    }
                }
            }

            return product;
        } catch (SQLException e) {
            throw new RuntimeException("Error saving product", e);
        }
    }

    @Override
    public Optional<Product> findById(Long id) {
        try (Connection connection = DatabaseConfig.getConnection();
                PreparedStatement statement = connection.prepareStatement(SELECT_PRODUCT_BY_ID)) {

            statement.setLong(1, id);

            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    return Optional.of(mapResultSetToProduct(resultSet));
                }
            }

            return Optional.empty();
        } catch (SQLException e) {
            throw new RuntimeException("Error finding product by id", e);
        }
    }

    @Override
    public List<Product> findAll() {
        List<Product> products = new ArrayList<>();

        try (Connection connection = DatabaseConfig.getConnection();
                PreparedStatement statement = connection.prepareStatement(SELECT_ALL_PRODUCTS);
                ResultSet resultSet = statement.executeQuery()) {

            while (resultSet.next()) {
                products.add(mapResultSetToProduct(resultSet));
            }

        } catch (SQLException e) {
            throw new RuntimeException("Error finding all products", e);
        }

        return products;
    }

    @Override
    public Product update(Product product) {
        try (Connection connection = DatabaseConfig.getConnection();
                PreparedStatement statement = connection.prepareStatement(UPDATE_PRODUCT)) {

            product.setUpdatedAt(LocalDateTime.now());

            statement.setString(1, product.getName());
            statement.setString(2, product.getDescription());
            statement.setBigDecimal(3, product.getPrice());
            statement.setInt(4, product.getStock());
            statement.setString(5, product.getCategory());
            statement.setTimestamp(6, Timestamp.valueOf(product.getUpdatedAt()));
            statement.setLong(7, product.getId());

            int rowsAffected = statement.executeUpdate();

            if (rowsAffected == 0) {
                throw new RuntimeException("Product not found with id: " + product.getId());
            }

            return product;
        } catch (SQLException e) {
            throw new RuntimeException("Error updating product", e);
        }
    }

    @Override
    public boolean deleteById(Long id) {
        try (Connection connection = DatabaseConfig.getConnection();
                PreparedStatement statement = connection.prepareStatement(DELETE_PRODUCT)) {

            statement.setLong(1, id);

            int rowsAffected = statement.executeUpdate();
            return rowsAffected > 0;

        } catch (SQLException e) {
            throw new RuntimeException("Error deleting product", e);
        }
    }

    public List<Product> findByCategory(String category) {
        List<Product> products = new ArrayList<>();

        try (Connection connection = DatabaseConfig.getConnection();
                PreparedStatement statement = connection.prepareStatement(SELECT_PRODUCTS_BY_CATEGORY)) {

            statement.setString(1, category);

            try (ResultSet resultSet = statement.executeQuery()) {
                while (resultSet.next()) {
                    products.add(mapResultSetToProduct(resultSet));
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException("Error finding products by category", e);
        }

        return products;
    }

    public List<Product> findByPriceRange(BigDecimal minPrice, BigDecimal maxPrice) {
        List<Product> products = new ArrayList<>();

        try (Connection connection = DatabaseConfig.getConnection();
                PreparedStatement statement = connection.prepareStatement(SELECT_PRODUCTS_BY_PRICE_RANGE)) {

            statement.setBigDecimal(1, minPrice);
            statement.setBigDecimal(2, maxPrice);

            try (ResultSet resultSet = statement.executeQuery()) {
                while (resultSet.next()) {
                    products.add(mapResultSetToProduct(resultSet));
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException("Error finding products by price range", e);
        }

        return products;
    }

    private Product mapResultSetToProduct(ResultSet resultSet) throws SQLException {
        Long id = resultSet.getLong("id");
        String name = resultSet.getString("name");
        String description = resultSet.getString("description");
        BigDecimal price = resultSet.getBigDecimal("price");
        Integer stock = resultSet.getInt("stock");
        String category = resultSet.getString("category");
        LocalDateTime createdAt = resultSet.getTimestamp("created_at").toLocalDateTime();
        LocalDateTime updatedAt = resultSet.getTimestamp("updated_at").toLocalDateTime();

        return new Product(id, name, description, price, stock, category, createdAt, updatedAt);
    }
}
