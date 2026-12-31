# Video Game Store API

A RESTful API for a video game store. It provides user authentication with JWT tokens, product and category browsing with search filters.

Built with **Spring Boot 4**, **Java 17**, **MySQL**, and **JWT authentication**.

## Tech Stack

| Technology | Purpose |
|---|---|
| Spring Boot 4.0.2 | Web framework (WebMVC, Security, Validation, Data JPA) |
| Java 17 | Language runtime |
| MySQL | Production database |
| H2 | In-memory database for tests |
| JJWT 0.11.1 | JWT token generation and validation |
| springdoc-openapi | OpenAPI 3 documentation (Swagger UI) |

## Project Structure

```
src/main/java/org/videogamestoreapi/
├── ECommerceApplication.java        # Spring Boot entry point
├── controllers/                     # REST controllers
│   ├── AuthenticationController.java
│   ├── ProductsController.java
│   ├── CategoriesController.java
│   └── ShoppingCartController.java
├── service/                         # Business logic
│   ├── UserService.java
│   ├── ProductService.java
│   ├── CategoryService.java
│   ├── ShoppingCartService.java
│   └── ProfileService.java
├── repository/                      # Spring Data JPA repositories
├── models/                          # JPA entities and DTOs
└── security/                        # JWT filter, token provider, security config
```

## Getting Started

### Prerequisites

- Java 17 or newer
- A running MySQL server (the Maven wrapper is included, so Maven is not required)

### Database Setup

Run the schema script to create the `videogamestore` database and its tables:

```sh
mysql -u root -p < database/create_database_videogamestore.sql
```

### Configuration

The application reads its database connection from environment variables (with the defaults shown):

| Environment Variable | Default | Description |
|---|---|---|
| `DB_NAME` | `videogamestore` | Database name |
| `DB_USERNAME` | `root` | MySQL username |
| `DB_PASSWORD` | `password` | MySQL password |

## Running the Application

```sh
# Windows
.\mvnw.cmd spring-boot:run

# macOS / Linux
./mvnw spring-boot:run
```

The API starts at `http://localhost:8080`.

## API Documentation

The full OpenAPI 3 specification is in [`openapi.yaml`](openapi.yaml) and is served by Swagger UI:

```
http://localhost:8080/swagger-ui.html
```

## Authentication

- `POST /register` — create a new account
- `POST /login` — authenticate and receive a JWT token

Protected endpoints require the token in the header:

```
Authorization: Bearer {token}
```

Tokens expire after 30 hours. Roles:

- `ROLE_USER` — standard user (cart, profile, orders)
- `ROLE_ADMIN` — can manage products and categories

## API Endpoints

| Method | Endpoint | Access | Description |
|---|---|---|---|
| POST | `/register` | Public | Register a new user |
| POST | `/login` | Public | Log in and receive a JWT |
| GET | `/products` | Public | Search/filter products (`cat`, `minPrice`, `maxPrice`, `subCategory`) |
| GET | `/products/{id}` | Public | Get a product by ID |
| POST | `/products` | Admin | Add a product |
| PUT | `/products/{id}` | Admin | Update a product |
| DELETE | `/products/{id}` | Admin | Delete a product |
| GET | `/categories` | Public | List all categories *(todo)* |
| GET | `/categories/{id}` | Public | Get a category by ID *(todo)* |
| GET | `/categories/{categoryId}/products` | Public | List products in a category *(todo)* |
| POST | `/categories` | Admin | Add a category *(todo)* |
| PUT | `/categories/{id}` | Admin | Update a category *(todo)* |
| DELETE | `/categories/{id}` | Admin | Delete a category *(todo)* |
| GET | `/cart` | User | Get the current user's cart *(todo)* |
| DELETE | `/cart` | User | Clear the cart *(todo)* |
| POST | `/cart/products/{productId}` | User | Add a product to the cart *(todo)* |
| PUT | `/cart/products/{productId}` | User | Update cart item quantity *(todo)* |
| GET | `/profile` | User | Get the current user's profile *(todo)* |
| PUT | `/profile` | User | Update the current user's profile *(todo)* |
| POST | `/orders` | User | Checkout — create an order from the cart *(todo)* |

Endpoints marked *(todo)* have controller stubs that are still to be implemented as part of the capstone assignments.

## Testing

Tests run against an in-memory H2 database:

```sh
.\mvnw.cmd test
```