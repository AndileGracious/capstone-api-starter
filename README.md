# Capstone API Starter

## Description of the Project
This is a Java Spring Boot back end for an online grocery store.
It handles categories, products, users, and a shopping cart.




## Features
-POST /register: registers a new user

-POST /login: logs in and returns a token

-GET /categories: shows all categories

-GET /categories/{id}: shows one category by id

-GET /categories/{id}/products: shows products in one category

-POST /categories: admin adds a category

-PUT /categories/{id}: admin updates a category

-DELETE /categories/{id}: admin deletes a category

-GET /products: shows products and can search/filter by category, price, and subcategory

-GET /products/{id}: shows one product by id

-POST /products: admin adds a product

-PUT /products/{id}: admin updates a product

-DELETE /products/{id}: admin deletes a product

-GET /cart: shows logged-in user's cart

-POST /cart/products/{productId}: adds a product to cart

-PUT /cart/products/{productId}: updates product quantity in cart

-DELETE /cart: clears the cart





## User Stories
-As a user, I want to view all categories so I can browse the store.

-As a user, I want to view one category by id so I can see category details.

-As a user, I want to view products in a category so I can find products in that category.

-As an admin, I want to add a category so I can add new sections to the store.

-As an admin, I want to update a category so I can fix or change category details.

-As an admin, I want to delete a category so I can remove categories that are no longer needed.

-As a user, I want to search and filter products correctly so I can find products by category, price, and subcategory.

-As an admin, I want product updates to save correctly so stock and other product details stay correct.

-As a user, I want to view my cart so I can see products I added.

-As a user, I want to add a product to my cart so I can buy it later.

-As a user, I want to update product quantity in my cart so I can change how many I want.

-As a user, I want to clear my cart so I can remove all products from my cart.


## Setup

### Prerequisites

- Java 17 (Amazon Corretto), the version used in class.
- IntelliJ IDEA Community Edition: <https://www.jetbrains.com/idea/download/>
- MySQL for the database
- Insomnia for testing API requests

### Running the application

1. Clone this repository, or download it as a zip and unzip it.
2. In IntelliJ: File > Open, pick the project folder (the one that holds `pom.xml`), press Open.
3. Wait for IntelliJ to finish indexing (progress bar at the bottom).
4. Open `src/main/java/com/pluralsight/YourMainClassName.java`. <!-- replace YourMainClassName with the class that has main -->
5. Right-click inside the file and choose Run 'YourMainClassName.main()'.

### Data and configuration

<!-- OPTIONAL. Anything the program needs that is not code: data files and where they must sit, files the
     program creates, a database script to run first, a settings file to edit (connection, port).
     If there is nothing, delete this subsection, heading included.
     Example:
     - `inventory.csv` sits at the project root, next to `pom.xml`. The program reads it at start.
     - `logs.txt` is created by the program at the project root on the first run. -->

- 

## Technologies Used

- Java 17
- IntelliJ IDEA
- Spring Boot
- REST API
- MySQL
- Insomnia
- Git and GitHub

## Demo

<img width="956" height="529" alt="Screenshot 2026-12-30 224213" src="https://github.com/user-attachments/assets/6262177a-212c-4515-b2df-f07cfb58fcc7" />


![Main menu](images/menu.png)

![One feature in action](images/feature.png)

## A piece of code I am proud of

<!-- Paste one short block of your own code (5 to 15 lines) between the three backticks, then write two
     or three sentences: what it does and why you chose to write it that way. This is what you show on
     demo day and what you talk about in an interview. -->

```java

```

## Future Work
- Decorate my project
- Do all the extra work

## Resources

- Java YearUp Fall 2026 hub: <https://raymaroun.github.io/yearup-java-fall2026/>
- Visual Hub from Raymod

## Author

- **ANDILE NCUBE**

## Thanks

- Thank you to Raymond for being a great instructor and providing all the resources needed always.
