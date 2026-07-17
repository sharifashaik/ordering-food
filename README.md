# 🍔 FoodHub – Online Food Ordering & Management System

FoodHub is a production-ready, full-stack enterprise web application built on the **Java EE / Jakarta EE** platform. Adhering strictly to the **Model-View-Controller (MVC)** architectural pattern and leveraging **Data Access Objects (DAO)** for clean database isolation, FoodHub provides a complete system for customers to browse restaurants, manage an active cart, place orders, and for administrators to control operations.

---

## 📖 Deep Architectural Breakdown

### 🏛️ Model-View-Controller (MVC) Flow
FoodHub separates concerns elegantly across three main tiers:
1. **The View (Presentation Layer):** Created using **JavaServer Pages (JSP)**, CSS, and interactive client-side JavaScript. This tier captures user interactions (like clicking "Add to Cart" or "Checkout") and displays dynamic backend data.
2. **The Controller (Routing Layer):** Implemented via **Java Servlets**. Servlets intercept incoming HTTP `GET` and `POST` requests, validate sessions, interact with the business logic, and dispatch the request to the correct JSP view.
3. **The Model (Data Layer):** Composed of clean **POJOs (Plain Old Java Objects)** mapping directly to your relational database tables (e.g., `User.java`, `Restaurant.java`, `Order.java`).

### 💾 Data Access Object (DAO) Pattern
To prevent the application code from tightly coupling with the database driver, data access logic is entirely encapsulated in the `dao` package. Every major entity uses an interface paired with a JDBC implementation class:
* **Separation:** Servlets call methods like `UserDAO.validateUser()` or `MenuDAO.getMenuByRestaurantId()` without needing to know the underlying SQL logic.
* **Maintainability:** If you switch databases from MySQL to PostgreSQL or Oracle in the future, you only need to change the implementation files (`*DAOImpl.class`), leaving the rest of your application untouched.

---

## 🛠️ Extensive Component Analysis

### 🔑 Security & Session Management
* **`Register.class` & `Login.class`:** Handles user registration and authenticates credentials against database records. Upon successful authentication, user state is bound to an `HTTPSession` context.
* **`Logout.class`:** Programmatically invalidates user sessions, clears active caches, and redirects traffic safely back to the login portal.

### 🛒 The Stateful Shopping Cart Workflow
The shopping cart uses an innovative combination of standard database records and temporary servlet sessions:
* **`CartServlet.class`:** Listens for item selections. When an item is added, it initializes or updates a `CartItem` model representation inside the user's session container.
* **`CartDAOImpl.class`:** Syncs cart changes downstream to ensure that user selection configurations are retained even across platform dropouts or page updates.

### 💳 Transactional Checkout Operations
* **`CheckoutServlet.class`:** Packages compiled items, computes final localized summaries (`OrderSummary.class`), processes client billing metadata, and fires transactional queries via `OrderDAO`.
* **`OrderConfirmationServlet.class`:** Formulates structural order receipt payloads and directs users securely to `order-confirmation.jsp`.

### 👑 Administrative Operations Back-Office
* **`AdminDashboardServlet.class`:** Pulls high-level business metrics across the ecosystem.
* **`AdminRestaurantServlet.class` & `AdminOrderServlet.class`:** Empowers administrative operators with complete CRUD (Create, Read, Update, Delete) controls over platform menus, restaurant listings, and delivery dispatch streams.

---

## 📂 Detailed Project Tree

```text
FoodHub/
│
├── src/main/java/com/foodhub/
│   ├── dao/                            # Database interaction interface contracts
│   │   ├── CartDAO.java                # Declares cart mutation actions
│   │   ├── CartDAOImpl.java            # Concrete JDBC implementation for Cart queries
│   │   ├── MenuDAO / MenuDAOImpl        # Query maps for menu and item entities
│   │   ├── OrderDAO / OrderDAOImpl      # Secure processing for transactions and orders
│   │   ├── RestaurantDAO / ...         # Logic tracking available vendors
│   │   └── UserDAO / UserDAOImpl        # User queries and authentication matching
│   │
│   ├── model/                          # Data Models / Entity POJOs
│   │   ├── CartItem.java               # Structural unit representing selected food items
│   │   ├── MenuItem.java               # Details of individual dishes (Price, Description)
│   │   ├── Order.java / OrderItem.java  # Master details tracking historical invoice metrics
│   │   ├── OrderSummary.java           # Compiled data structures for invoice checkouts
│   │   ├── Restaurant.java             # Vendor profiling metrics (Name, Cuisine, Ratings)
│   │   └── User.java                   # User entity profiles (Customer or Admin flags)
│   │
│   ├── servlet/                        # HTTP Request controllers
│   │   ├── AdminDashboardServlet.java  # Admin view operations coordinator
│   │   ├── CartServlet.java            # Live session interception for shopping carts
│   │   ├── CheckoutServlet.java        # Finalized transaction dispatcher
│   │   ├── Login.java / Logout.java    # Standard access controllers
│   │   ├── MenuServlet.java            # Dynamically filters items by chosen location
│   │   └── Register.java               # Validates new system signups
│   │
│   └── utility/                        # Shared internal application dependencies
│       └── DBConnection.java           # Central database driver connection manager
│
└── src/main/webapp/                    # User Interface compilation directory
    ├── css/                            # External styling architectures
    ├── js/                             # Dynamic DOM modifiers and AJAX utilities
    ├── includes/                       # Embedded template slices (headers, footers)
    ├── WEB-INF/                        # Enterprise deployment descriptors & rules
    │
    └── *.jsp                           # Compiled views (index, menu, cart, checkout, etc.)
