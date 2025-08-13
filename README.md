# 🍕 FoodApp: Online Food Ordering System

This is a full-stack Java web application designed to simulate an online food ordering system. It provides a complete user journey, from browsing restaurants and menus to placing and tracking orders.

-----

## ✨ Features

  * **User Authentication:** Secure user registration and login functionalities.
  * **Restaurant Browsing:** View a list of available restaurants, each displayed with its **actual image**, name, and address.
  * **Dynamic Menus:** Explore detailed menus for each restaurant, showing food items with descriptions, prices, and **corresponding images**.
  * **Shopping Cart Management:** Add items to a dynamic cart, update item quantities, and remove items before checkout.
  * **Order Placement:** A streamlined checkout process to finalize orders, which are then persisted in the database.
  * **Order History:** Track past orders with detailed views, including order date, total amount, status, and individual items within each order.
  * **Modern UI:** Enhanced user interface with custom CSS for a clean and responsive design.

-----

## 🚀 Technologies Used

  * **Backend:** Java (Servlets, JSPs, JDBC)
  * **Database:** MySQL
  * **Web Server:** Apache Tomcat 10.x (Jakarta EE 6.0 compatible)
  * **Frontend:** HTML, CSS (custom styling)
  * **Development Environment:** Eclipse IDE

-----

## 🛠️ Getting Started

Follow these steps to set up and run the FoodApp project locally.

### Prerequisites

  * **Java Development Kit (JDK) 17+**
  * **Apache Tomcat 10.x**
  * **MySQL Server 8.0+**
  * **MySQL Connector/J (JDBC Driver)**: Download the `.jar` file.
  * **Eclipse IDE for Enterprise Java and Web Developers**

### Database Setup

1.  **Open your MySQL client** (e.g., MySQL Workbench, command line).

2.  **Execute the provided SQL script** to create the `foodapp_db` database and all necessary tables, populated with sample data including image URLs for restaurants and food items.

    ```sql
    -- Create the database
    CREATE DATABASE IF NOT EXISTS `foodapp_db`;
    USE `foodapp_db`;

    -- Drop tables if they exist to start with a clean slate
    DROP TABLE IF EXISTS `order_items`;
    DROP TABLE IF EXISTS `orders`;
    DROP TABLE IF EXISTS `food_items`;
    DROP TABLE IF EXISTS `restaurants`;
    DROP TABLE IF EXISTS `users`;

    --
    -- Table structure for table `users`
    --
    CREATE TABLE `users` (
      `id` INT NOT NULL AUTO_INCREMENT,
      `username` VARCHAR(50) NOT NULL UNIQUE,
      `password` VARCHAR(255) NOT NULL,
      `email` VARCHAR(100) NOT NULL UNIQUE,
      `role` ENUM('user', 'admin') NOT NULL DEFAULT 'user',
      `created_at` TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
      PRIMARY KEY (`id`)
    ) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

    --
    -- Table structure for table `restaurants`
    --
    CREATE TABLE `restaurants` (
      `id` INT NOT NULL AUTO_INCREMENT,
      `name` VARCHAR(100) NOT NULL,
      `address` VARCHAR(255) NOT NULL,
      `created_at` TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
      `image_url` VARCHAR(255) DEFAULT 'https://placehold.co/300x200/cccccc/000000?text=Restaurant+Image',
      PRIMARY KEY (`id`)
    ) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

    --
    -- Table structure for table `food_items`
    --
    CREATE TABLE `food_items` (
      `id` INT NOT NULL AUTO_INCREMENT,
      `name` VARCHAR(100) NOT NULL,
      `description` TEXT,
      `price` DECIMAL(10, 2) NOT NULL,
      `restaurant_id` INT,
      `created_at` TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
      `image_url` VARCHAR(255) DEFAULT 'https://placehold.co/150x100/cccccc/000000?text=Food+Item',
      PRIMARY KEY (`id`),
      FOREIGN KEY (`restaurant_id`) REFERENCES `restaurants` (`id`) ON DELETE CASCADE
    ) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

    --
    -- Table structure for table `orders`
    --
    CREATE TABLE `orders` (
      `id` INT NOT NULL AUTO_INCREMENT,
      `user_id` INT,
      `order_date` TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
      `total_amount` DECIMAL(10, 2) NOT NULL,
      `status` ENUM('pending', 'completed', 'cancelled') NOT NULL DEFAULT 'pending',
      PRIMARY KEY (`id`),
      FOREIGN KEY (`user_id`) REFERENCES `users` (`id`) ON DELETE CASCADE
    ) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

    --
    -- Table structure for table `order_items`
    --
    CREATE TABLE `order_items` (
      `id` INT NOT NULL AUTO_INCREMENT,
      `order_id` INT,
      `food_item_id` INT,
      `quantity` INT NOT NULL,
      `price` DECIMAL(10, 2) NOT NULL,
      PRIMARY KEY (`id`),
      FOREIGN KEY (`order_id`) REFERENCES `orders` (`id`) ON DELETE CASCADE,
      FOREIGN KEY (`food_item_id`) REFERENCES `food_items` (`id`) ON DELETE CASCADE
    ) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;


    --
    -- Sample data for `users`
    --
    INSERT INTO `users` (`username`, `password`, `email`, `role`) VALUES
    ('john_doe', 'password123', 'john@example.com', 'user'),
    ('admin_user', 'adminpass', 'admin@example.com', 'admin');

    --
    -- Sample data for `restaurants` with actual image URLs
    --
    INSERT INTO `restaurants` (`name`, `address`, `image_url`) VALUES
    ('Pizza Palace', '123 Main St, Anytown', 'https://images.unsplash.com/photo-1593560704563-f1a66ceefe2a?q=80&w=2070&auto=format&fit=crop&ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D'),
    ('Burger Barn', '456 Oak Ave, Anytown', 'https://images.unsplash.com/photo-1571091711184-ea72ce5af0d3?q=80&w=2070&auto=format&fit=crop&ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D'),
    ('Taco Fiesta', '789 Fiesta Blvd, Anytown', 'https://images.unsplash.com/photo-1565299624946-b28f40a0ae38?q=80&w=1981&auto=format&fit=crop&ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D');

    --
    -- Sample data for `food_items` with actual image URLs
    --
    INSERT INTO `food_items` (`name`, `description`, `price`, `restaurant_id`, `image_url`) VALUES
    ('Margherita Pizza', 'Classic pizza with tomato and mozzarella', 9.99, 1, 'https://images.unsplash.com/photo-1594007654729-407edc4ef653?q=80&w=2070&auto=format&fit=crop&ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D'),
    ('Pepperoni Pizza', 'Pizza with a generous amount of pepperoni', 12.50, 1, 'https://images.unsplash.com/photo-1604382164759-c157f71607f2?q=80&w=2070&auto=format&fit=crop&ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D'),
    ('Classic Cheeseburger', 'Beef patty with cheese, lettuce, tomato', 8.75, 2, 'https://images.unsplash.com/photo-1568901346379-23c945093d58?q=80&w=2070&auto=format&fit=crop&ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D'),
    ('Veggie Burger', 'A plant-based patty with fresh toppings', 9.25, 2, 'https://images.unsplash.com/photo-1550547647-0654497e704d?q=80&w=2070&auto=format&fit=crop&ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D'),
    ('Chicken Taco', 'Spicy chicken with fresh salsa in a soft tortilla', 3.50, 3, 'https://images.unsplash.com/photo-1570190533500-b0588691535e?q=80&w=2070&auto=format&fit=crop&ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D'),
    ('Beef Burrito', 'Seasoned beef, rice, beans, and cheese wrapped in a large tortilla', 9.00, 3, 'https://images.unsplash.com/photo-1528452932179-c56784364024?q=80&w=2070&auto=format&fit=crop&ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D');
    ```

### Eclipse Project Setup

1.  **Import Project:** If you don't have the project in Eclipse, import it as an existing project.
2.  **Update Java Files:** Ensure all your Java files (`.java`) in `src/com/foodapp/...` are updated to the latest versions. This includes models (`Restaurant.java`, `FoodItem.java`), DAOs (`RestaurantDAO.java`, `FoodItemDAO.java`), and servlets, especially `RegisterServlet.java` which had a bug fix.
3.  **Update `DBUtil.java`:** Open `src/com/foodapp/util/DBUtil.java` and replace `"your_password"` with your actual MySQL `root` user password.
4.  **Add JDBC Driver:**
      * Place the downloaded `mysql-connector-j-x.x.x.jar` file into your project's `WebContent/WEB-INF/lib/` folder.
      * Alternatively, add it to the project's build path: Right-click project \> **Properties \> Java Build Path \> Libraries \> Add External JARs...**.
5.  **Update Web Content:**
      * Ensure `WebContent/css/style.css` is updated with the enhanced CSS.
      * Verify `WebContent/WEB-INF/web.xml` is present and correctly configured for welcome files.
      * Confirm `WebContent/WEB-INF/jspf/header.jspf` and `footer.jspf` are correctly placed in the `jspf` folder.
      * Update all other JSP files in `WebContent/` to their latest versions, including the `<%@ include ... %>` directives for the header and footer.
6.  **Configure Project Facets:**
      * Right-click `FoodApp` project \> **Properties \> Project Facets**.
      * Ensure "Dynamic Web Module" (version 6.0) and "Java" (version 17+) are checked.
7.  **Configure Deployment Assembly:**
      * Right-click `FoodApp` project \> **Properties \> Deployment Assembly**.
      * Ensure `src/` is mapped to `/WEB-INF/classes` and `WebContent` is mapped to `/`. Also, confirm any external JARs are mapped to `/WEB-INF/lib`.

### Running the Application

1.  **Stop Tomcat:** In Eclipse's **Servers** view, right-click your Tomcat server and select **Stop**.
2.  **Clean Tomcat Work Directory:** Right-click the Tomcat server and select **Clean Tomcat Work Directory...**.
3.  **Clean Project:** In Eclipse, go to **Project \> Clean...**, select `FoodApp`, and click **Clean**.
4.  **Add Project to Server:** If `FoodApp` is not listed under your Tomcat server in the Servers view, drag and drop it onto the server, or right-click the server and choose **Add and Remove...**.
5.  **Start Tomcat:** Right-click the Tomcat server and select **Start**.
6.  **Access in Browser:** Open your web browser and navigate to `http://localhost:8080/FoodApp/`.

-----

## 📂 Project Structure

```
FoodApp/
├── src/
│   ├── com/foodapp/
│   │   ├── dao/                 # Data Access Objects (e.g., UserDAO)
│   │   ├── model/               # Data Models (e.g., User, Restaurant)
│   │   ├── servlet/             # Controllers (e.g., LoginServlet)
│   │   └── util/                # Utility classes (e.g., DBUtil)
│
├── WebContent/
│   ├── WEB-INF/
│   │   ├── classes/             # Compiled Java classes
│   │   ├── lib/                 # External JARs (e.g., MySQL Connector/J)
│   │   ├── jspf/                # JSP Fragments (header.jspf, footer.jspf)
│   │   └── web.xml              # Deployment Descriptor
│   ├── css/                     # Stylesheets (style.css)
│   ├── images/                  # Local images (if used)
│   ├── index.jsp                # Home page
│   ├── login.jsp                # Login page
│   ├── register.jsp             # Registration page
│   ├── restaurants.jsp          # List of restaurants
│   ├── menu.jsp                 # Restaurant menu
│   ├── cart.jsp                 # Shopping cart
│   ├── orderconfirmation.jsp    # Order confirmation
│   ├── orderhistory.jsp         # User's order history
│   ├── orderdetail.jsp          # Detailed order view
│   └── logout.jsp               # Logout handler
```

-----

## 🤝 Contributing

Feel free to fork this repository, implement new features, and submit pull requests.

## 📝 License

This project is open-source.

-----

Feel free to ask if you have any more questions or want to explore further enhancements\!
