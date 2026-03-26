-- LuXBite Food Delivery App
CREATE DATABASE IF NOT EXISTS fooddelivery2;
USE fooddelivery2;
CREATE TABLE users (
    user_id INT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(50) UNIQUE NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL,
    full_name VARCHAR(100) NOT NULL,
    phone VARCHAR(15) NOT NULL,
    address TEXT, city VARCHAR(50), pincode VARCHAR(10),
    user_type ENUM('CUSTOMER','DELIVERY_PARTNER') DEFAULT 'CUSTOMER',
    is_active BOOLEAN DEFAULT TRUE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);
CREATE TABLE admins (
    admin_id INT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(50) UNIQUE NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL,
    full_name VARCHAR(100) NOT NULL,
    role VARCHAR(50) DEFAULT 'ADMIN',
    is_active BOOLEAN DEFAULT TRUE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
CREATE TABLE restaurants (
    restaurant_id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL, description TEXT,
    cuisine_type VARCHAR(100), address TEXT NOT NULL,
    city VARCHAR(50) NOT NULL, pincode VARCHAR(10),
    phone VARCHAR(15) NOT NULL, email VARCHAR(100),
    image_url VARCHAR(255), rating DECIMAL(3,2) DEFAULT 0.00,
    delivery_time VARCHAR(50), is_active BOOLEAN DEFAULT TRUE,
    opening_time TIME, closing_time TIME,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);
CREATE TABLE categories (
    category_id INT PRIMARY KEY AUTO_INCREMENT,
    category_name VARCHAR(50) UNIQUE NOT NULL,
    description TEXT, image_url VARCHAR(255),
    is_active BOOLEAN DEFAULT TRUE
);
CREATE TABLE menu_items (
    item_id INT PRIMARY KEY AUTO_INCREMENT,
    restaurant_id INT NOT NULL, category_id INT,
    item_name VARCHAR(100) NOT NULL, description TEXT,
    price DECIMAL(10,2) NOT NULL, image_url VARCHAR(255),
    is_vegetarian BOOLEAN DEFAULT FALSE,
    is_available BOOLEAN DEFAULT TRUE,
    discount_percentage DECIMAL(5,2) DEFAULT 0.00,
    rating DECIMAL(3,2) DEFAULT 0.00,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (restaurant_id) REFERENCES restaurants(restaurant_id) ON DELETE CASCADE,
    FOREIGN KEY (category_id) REFERENCES categories(category_id) ON DELETE SET NULL
);
CREATE TABLE cart (
    cart_id INT PRIMARY KEY AUTO_INCREMENT,
    user_id INT NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(user_id) ON DELETE CASCADE
);
CREATE TABLE cart_items (
    cart_item_id INT PRIMARY KEY AUTO_INCREMENT,
    cart_id INT NOT NULL, item_id INT NOT NULL,
    quantity INT NOT NULL DEFAULT 1, price DECIMAL(10,2) NOT NULL,
    FOREIGN KEY (cart_id) REFERENCES cart(cart_id) ON DELETE CASCADE,
    FOREIGN KEY (item_id) REFERENCES menu_items(item_id) ON DELETE CASCADE
);
CREATE TABLE orders (
    order_id INT PRIMARY KEY AUTO_INCREMENT,
    user_id INT NOT NULL, restaurant_id INT NOT NULL,
    order_status ENUM('PENDING','CONFIRMED','PREPARING','OUT_FOR_DELIVERY','DELIVERED','CANCELLED') DEFAULT 'PENDING',
    total_amount DECIMAL(10,2) NOT NULL,
    delivery_address TEXT NOT NULL,
    delivery_charge DECIMAL(10,2) DEFAULT 0.00,
    tax_amount DECIMAL(10,2) DEFAULT 0.00,
    discount_amount DECIMAL(10,2) DEFAULT 0.00,
    final_amount DECIMAL(10,2) NOT NULL,
    payment_method VARCHAR(50),
    payment_status ENUM('PENDING','COMPLETED','FAILED') DEFAULT 'PENDING',
    delivery_partner_id INT,
    order_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    estimated_delivery_time DATETIME, actual_delivery_time DATETIME,
    FOREIGN KEY (user_id) REFERENCES users(user_id),
    FOREIGN KEY (restaurant_id) REFERENCES restaurants(restaurant_id),
    FOREIGN KEY (delivery_partner_id) REFERENCES users(user_id)
);
CREATE TABLE order_items (
    order_item_id INT PRIMARY KEY AUTO_INCREMENT,
    order_id INT NOT NULL, item_id INT NOT NULL,
    item_name VARCHAR(100) NOT NULL, quantity INT NOT NULL,
    price DECIMAL(10,2) NOT NULL, subtotal DECIMAL(10,2) NOT NULL,
    FOREIGN KEY (order_id) REFERENCES orders(order_id) ON DELETE CASCADE,
    FOREIGN KEY (item_id) REFERENCES menu_items(item_id)
);
CREATE TABLE payments (
    payment_id INT PRIMARY KEY AUTO_INCREMENT,
    order_id INT NOT NULL, payment_method VARCHAR(50) NOT NULL,
    payment_status ENUM('PENDING','COMPLETED','FAILED','REFUNDED') DEFAULT 'PENDING',
    transaction_id VARCHAR(100) UNIQUE,
    amount DECIMAL(10,2) NOT NULL,
    payment_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (order_id) REFERENCES orders(order_id) ON DELETE CASCADE
);
CREATE TABLE delivery_tracking (
    tracking_id INT PRIMARY KEY AUTO_INCREMENT,
    order_id INT NOT NULL,
    status ENUM('ORDER_PLACED','RESTAURANT_ACCEPTED','FOOD_PREPARING','OUT_FOR_DELIVERY','NEARBY','DELIVERED') DEFAULT 'ORDER_PLACED',
    location VARCHAR(255), latitude DECIMAL(10,8), longitude DECIMAL(11,8),
    estimated_time INT, notes TEXT,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (order_id) REFERENCES orders(order_id) ON DELETE CASCADE
);
CREATE TABLE reviews (
    review_id INT PRIMARY KEY AUTO_INCREMENT,
    user_id INT NOT NULL, restaurant_id INT, order_id INT,
    rating INT NOT NULL CHECK (rating BETWEEN 1 AND 5),
    review_text TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(user_id) ON DELETE CASCADE,
    FOREIGN KEY (restaurant_id) REFERENCES restaurants(restaurant_id) ON DELETE CASCADE,
    FOREIGN KEY (order_id) REFERENCES orders(order_id) ON DELETE CASCADE
);
INSERT INTO admins(username,email,password,full_name,role)
  VALUES('admin','admin@luxbite.com','admin123','System Admin','SUPER_ADMIN');
INSERT INTO categories(category_name,description) VALUES
  ('Appetizers','Starters'),('Main Course','Main dishes'),
  ('Desserts','Sweet treats'),('Beverages','Drinks'),
  ('Fast Food','Quick bites'),('Pizza','Pizzas'),
  ('Biryani','Rice dishes'),('Chinese','Asian cuisine'),
  ('South Indian','South Indian food'),('North Indian','North Indian food');
INSERT INTO restaurants(name,description,cuisine_type,address,city,pincode,phone,rating,delivery_time,opening_time,closing_time) VALUES
  ('Spice Paradise','Authentic Indian cuisine','Indian','123 MG Road','Bangalore','560001','9876543210',4.5,'30-40 mins','10:00:00','23:00:00'),
  ('Pizza Hub','Best pizzas in town','Italian','456 Brigade Road','Bangalore','560001','9876543211',4.3,'25-35 mins','11:00:00','23:30:00'),
  ('Dragon Wok','Chinese and Asian fusion','Chinese','789 Koramangala','Bangalore','560034','9876543212',4.6,'35-45 mins','12:00:00','23:00:00'),
  ('Biryani House','Aromatic biryanis','Indian','321 Indiranagar','Bangalore','560038','9876543213',4.7,'40-50 mins','11:30:00','22:30:00'),
  ('Burger Castle','Juicy burgers','Fast Food','654 Whitefield','Bangalore','560066','9876543214',4.2,'20-30 mins','10:00:00','01:00:00');
INSERT INTO menu_items(restaurant_id,category_id,item_name,description,price,is_vegetarian,discount_percentage,rating) VALUES
  (1,2,'Butter Chicken','Creamy tomato curry',350.00,FALSE,10.00,4.8),
  (1,2,'Paneer Tikka Masala','Cottage cheese in gravy',280.00,TRUE,5.00,4.6),
  (1,1,'Chicken Tikka','Marinated grilled chicken',220.00,FALSE,0.00,4.5),
  (1,9,'Masala Dosa','Crispy rice crepe',120.00,TRUE,0.00,4.7),
  (1,4,'Mango Lassi','Yogurt mango drink',80.00,TRUE,0.00,4.4),
  (2,6,'Margherita Pizza','Classic tomato cheese',250.00,TRUE,15.00,4.5),
  (2,6,'Pepperoni Pizza','Loaded pepperoni',350.00,FALSE,10.00,4.7),
  (2,6,'Veggie Supreme','Fresh veggie pizza',320.00,TRUE,10.00,4.4),
  (2,1,'Garlic Bread','Garlic butter bread',120.00,TRUE,0.00,4.3),
  (2,4,'Coca Cola','Chilled soft drink',50.00,TRUE,0.00,4.0),
  (3,8,'Hakka Noodles','Stir-fried noodles',180.00,TRUE,5.00,4.5),
  (3,8,'Chicken Fried Rice','Fried rice chicken',220.00,FALSE,5.00,4.6),
  (3,8,'Manchurian','Veggie balls spicy sauce',200.00,TRUE,0.00,4.4),
  (3,2,'Szechuan Chicken','Spicy Szechuan sauce',280.00,FALSE,10.00,4.7),
  (3,4,'Green Tea','Hot green tea',60.00,TRUE,0.00,4.2),
  (4,7,'Chicken Biryani','Aromatic rice chicken',280.00,FALSE,0.00,4.9),
  (4,7,'Mutton Biryani','Flavorful rice mutton',350.00,FALSE,0.00,4.8),
  (4,7,'Veg Biryani','Fragrant vegetable rice',220.00,TRUE,5.00,4.5),
  (4,1,'Chicken 65','Spicy fried chicken',180.00,FALSE,0.00,4.6),
  (4,4,'Buttermilk','Spiced buttermilk',40.00,TRUE,0.00,4.3),
  (5,5,'Classic Burger','Beef patty cheese',180.00,FALSE,10.00,4.4),
  (5,5,'Veggie Burger','Vegetable patty burger',150.00,TRUE,10.00,4.2),
  (5,5,'Chicken Burger','Grilled chicken burger',200.00,FALSE,5.00,4.5),
  (5,5,'French Fries','Crispy golden fries',100.00,TRUE,0.00,4.3),
  (5,4,'Chocolate Shake','Thick chocolate shake',120.00,TRUE,0.00,4.6);
