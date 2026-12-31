EasyShop | E-Commerce API Capstone 3
Description of the Project

EasyShop is an e-commerce application developed using Java, Spring Boot, and MySQL as part of the Year Up United Java Focus Academy.

The project involved improving an existing online shopping application by fixing backend bugs, implementing new features, and testing REST API endpoints.

Customers can browse products, search by category and price, manage shopping carts, update their profiles, and complete purchases.

The backend uses Spring Data JPA for database operations and Spring Security with JWT for authentication and authorization.

Repository

GitHub Repository: EasyShop E-Commerce API Capstone 3

GitHub Profile: Mohammad5800

Technologies Used
Java
Spring Boot
Spring Data JPA
Spring Security
JWT Authentication
MySQL
Maven
IntelliJ IDEA
Insomnia
Git and GitHub
HTML, CSS, and JavaScript (provided frontend)
Features
Category Management
View all categories
Search categories by ID
Add new categories
Update categories
Delete categories
Restrict category modifications to administrators
Product Management
View available products
Search products by category
Search products by subcategory
Filter products by minimum and maximum prices
Update product information
Manage product stock quantities
Shopping Cart
Add products to the cart
Increase product quantities
Update quantities
Calculate cart totals
Clear the shopping cart
Save cart information in MySQL
User Profile
View customer information
Update personal information
Save profile changes
Protect profile endpoints with authentication
Checkout
Create customer orders
Save order details in MySQL
Save order line items
Prevent checkout with an empty cart
Clear the shopping cart after checkout
Bugs Fixed

During development, I identified and fixed several backend issues.

1. Category API Bug

The category endpoint returned 404 Not Found because the controller was missing REST annotations and mappings.

I implemented the missing controller configuration and connected it to the category service.

2. Category Not Found Bug

The API returned 200 OK when a requested category did not exist.

I updated the controller to return 404 Not Found correctly.

3. Product Search Bug

The product search excluded non-featured products.

I removed the featured-only filter so searches could include all matching products.

4. Product Stock Update Bug

Product stock quantities were not updating correctly.

I updated ProductService.java to save changes to product stock.

User Stories
As a customer, I want to browse products so that I can find items to purchase.
As a customer, I want to search by category and price so that I can find products within my budget.
As a customer, I want to add products to my shopping cart so that I can purchase multiple items.
As a customer, I want to update product quantities so that I can manage my order.
As a customer, I want to update my profile so that my personal information stays accurate.
As a customer, I want to complete checkout so that I can purchase my selected products.
As an administrator, I want to manage categories and products so that the store information stays updated.
Setup
Prerequisites
Java (version required by the project's pom.xml)
IntelliJ IDEA
MySQL Server
MySQL Workbench
Maven
Insomnia
Git
Running the Application

Step 1: Clone the EasyShop API repository.

Step 2: Open the project in IntelliJ IDEA.

Step 3: Run the EasyShop database script:

database/create_database_easyshop.sql

Step 4: Configure the MySQL connection in:

src/main/resources/application.properties

Step 5: Run:

ECommerceApplication.java

Step 6: Open Insomnia and test the API at:

http://localhost:8080

API Testing

I used Insomnia to test the application's REST API endpoints.

The testing collection includes:

Phase 1: Category Management
Phase 2: Product Bug Fixes
Phase 3: Shopping Cart
Phase 4: User Profile
Phase 5: Checkout

Tests cover successful requests, authentication, authorization, error handling, and database operations.

Demo
<img width="914" height="491" alt="image" src="https://github.com/user-attachments/assets/53be4616-aa91-491c-a6c6-1d04a0c46044" />

EasyShop Website
<img width="954" height="503" alt="image" src="https://github.com/user-attachments/assets/f8ce3c9f-2706-4fbf-8782-7d8b7670cbeb" />

Shopping Cart
<img width="560" height="476" alt="image" src="https://github.com/user-attachments/assets/d48f0d0c-1900-49e8-abeb-d6fb736a3e2d" />

Insomnia API Testing
<img width="1918" height="1048" alt="image" src="https://github.com/user-attachments/assets/73ff5eae-6568-4db1-b358-af589da24cb1" />

GitHub Project Board
<img width="950" height="458" alt="image" src="https://github.com/user-attachments/assets/0e711673-2dff-4c0f-bdfb-495d4a85e746" />

A Piece of Code I Am Proud Of
public List<Product> search(
        Integer categoryId,
        BigDecimal minPrice,
        BigDecimal maxPrice,
        String subCategory)
{
    List<Product> products = categoryId != null
            ? productRepository.findByCategoryId(categoryId)
            : productRepository.findAll();
 
    return products.stream()
            .filter(p -> minPrice == null ||
                    p.getPrice().compareTo(minPrice) >= 0)
            .filter(p -> maxPrice == null ||
                    p.getPrice().compareTo(maxPrice) <= 0)
            .filter(p -> subCategory == null ||
                    subCategory.equalsIgnoreCase(p.getSubCategory()))
            .toList();
}

This code allows customers to search for products using multiple filters.

I am proud of this code because I fixed a bug that excluded non-featured products. Now the search can return all matching products, regardless of whether they are featured.

Future Work
Add more automated unit tests
Improve API error handling
Add product reviews and ratings
Improve the shopping experience
Add order history for customers
Improve frontend design and responsiveness
Resources
Year Up United
Oracle Java Documentation
Spring Boot Documentation
MySQL Documentation
GitHub Documentation
Author

Mohammad Tayeb

Year Up United | Java Focus Academy

GitHub Profile: Mohammad5800

Acknowledgments

Thank you to my instructors and classmates for their guidance and feedback throughout this project.

Thank you to Year Up United and the Java Focus Academy for providing the opportunity to strengthen my software development skills.
