# Java JDBC CRUD Project

Este proyecto demuestra el uso de Java con JDBC para realizar operaciones CRUD (Create, Read, Update, Delete) utilizando el patrón DAO (Data Access Object).

## Características

- ✅ Dos entidades: `User` y `Product`
- ✅ Implementación completa del patrón DAO
- ✅ Operaciones CRUD para ambas entidades
- ✅ Configuración flexible de base de datos
- ✅ Soporte para H2 (desarrollo) y MySQL (producción)
- ✅ DevContainer para desarrollo fácil

## Estructura del Proyecto

```
src/main/java/com/example/
├── config/
│   └── DatabaseConfig.java      # Configuración de base de datos
├── dao/
│   ├── GenericDAO.java          # Interfaz genérica DAO
│   ├── UserDAO.java             # DAO para User
│   └── ProductDAO.java          # DAO para Product
├── model/
│   ├── User.java                # Entidad User
│   └── Product.java             # Entidad Product
├── util/
│   └── DatabaseInitializer.java # Inicializador de BD
└── Main.java                    # Clase principal con demo
```

## Entidades

### User

- `id` (Long) - Clave primaria
- `name` (String) - Nombre del usuario
- `email` (String) - Email único
- `password` (String) - Contraseña
- `createdAt` (LocalDateTime) - Fecha de creación
- `updatedAt` (LocalDateTime) - Fecha de actualización

### Product

- `id` (Long) - Clave primaria
- `name` (String) - Nombre del producto
- `description` (String) - Descripción
- `price` (BigDecimal) - Precio
- `stock` (Integer) - Cantidad en stock
- `category` (String) - Categoría
- `createdAt` (LocalDateTime) - Fecha de creación
- `updatedAt` (LocalDateTime) - Fecha de actualización

## Operaciones CRUD Disponibles

### Operaciones Básicas (Ambas Entidades)

- `save(entity)` - Crear nueva entidad
- `findById(id)` - Buscar por ID
- `findAll()` - Obtener todas las entidades
- `update(entity)` - Actualizar entidad
- `deleteById(id)` - Eliminar por ID
- `exists(id)` - Verificar existencia

### Operaciones Personalizadas

#### UserDAO

- `findByEmail(email)` - Buscar usuario por email

#### ProductDAO

- `findByCategory(category)` - Buscar productos por categoría
- `findByPriceRange(min, max)` - Buscar productos por rango de precio

## Configuración de Base de Datos

El proyecto está configurado para usar H2 por defecto (base de datos en memoria), pero puede cambiarse fácilmente a MySQL editando el archivo `src/main/resources/database.properties`.

### H2 (Por defecto)

```properties
db.url=jdbc:h2:mem:testdb;DB_CLOSE_DELAY=-1;DB_CLOSE_ON_EXIT=FALSE
db.username=sa
db.password=
db.driver=org.h2.Driver
```

### MySQL

```properties
db.url=jdbc:mysql://localhost:3306/testdb?useSSL=false&serverTimezone=UTC
db.username=root
db.password=password
db.driver=com.mysql.cj.jdbc.Driver
```

## Ejecución

### Con DevContainer (Recomendado)

1. Abre el proyecto en VS Code
2. Instala la extensión "Dev Containers"
3. Presiona `Ctrl+Shift+P` y ejecuta "Dev Containers: Reopen in Container"
4. El entorno se configurará automáticamente

### Localmente

1. Asegúrate de tener Java 17+ y Maven instalados
2. Ejecuta: `mvn clean compile`
3. Ejecuta: `mvn exec:java -Dexec.mainClass="com.example.Main"`

### Compilar y ejecutar manualmente

```bash
# Compilar
mvn clean compile

# Ejecutar
mvn exec:java -Dexec.mainClass="com.example.Main"

# O ejecutar los tests
mvn test
```

## Ejemplo de Uso

```java
// Crear DAOs
UserDAO userDAO = new UserDAO();
ProductDAO productDAO = new ProductDAO();

// Crear usuario
User user = new User("Juan Pérez", "juan@example.com", "password123");
user = userDAO.save(user);

// Buscar usuario
Optional<User> foundUser = userDAO.findById(user.getId());

// Crear producto
Product product = new Product("Laptop", "High-performance laptop",
                             new BigDecimal("1299.99"), 10, "Electronics");
product = productDAO.save(product);

// Buscar productos por categoría
List<Product> electronics = productDAO.findByCategory("Electronics");
```

## Dependencias

- **Java 17+**
- **Maven 3.6+**
- **MySQL Connector** (para MySQL)
- **H2 Database** (para desarrollo/testing)
- **JUnit 5** (para tests)

## DevContainer

El proyecto incluye una configuración de DevContainer que proporciona:

- Java 17
- Maven
- MySQL 8.0
- Extensiones de VS Code para Java
- Base de datos configurada automáticamente

## Contribuir

1. Fork el proyecto
2. Crea una rama para tu feature (`git checkout -b feature/AmazingFeature`)
3. Commit tus cambios (`git commit -m 'Add some AmazingFeature'`)
4. Push a la rama (`git push origin feature/AmazingFeature`)
5. Abre un Pull Request

## Licencia

Este proyecto está bajo la Licencia MIT - ve el archivo [LICENSE](LICENSE) para más detalles.
