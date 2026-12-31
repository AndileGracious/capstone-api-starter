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
<!-- Add anything else you used: a library, Maven plugins, an external tool. For a console app this list is short. That is fine. -->

## Demo

<!-- Pictures of the app running: the console for a console app, Insomnia or Swagger for an API.
     Screenshots are enough; a GIF is a bonus.
     1. Create a folder named `images` at the project root, next to `pom.xml`.
     2. Take screenshots of the app in the IntelliJ console (the menu, one feature, one error message):
          Windows: Win + Shift + S, drag a rectangle, then paste into Paint and save as PNG, or open the
                   notification and save. Save into the `images` folder.
          Mac:     Shift + Cmd + 4, drag a rectangle. The file lands on the Desktop; move it into `images`.
     3. Name the files by what they show: `images/menu.png`, `images/search.png`.
     4. Reference each one below with a relative path. No spaces in file names.
     5. Commit the images with the rest of your work (Git > Commit shows them as unversioned files: tick them).
     Optional GIF: LICEcap (free, Windows and Mac, <https://www.cockos.com/licecap/>) records a region of the
     screen straight to a .gif. Keep it under 10 seconds and under 10 MB, save it into `images`. -->

![Main menu](images/menu.png)

![One feature in action](images/feature.png)

## A piece of code I am proud of

<!-- Paste one short block of your own code (5 to 15 lines) between the three backticks, then write two
     or three sentences: what it does and why you chose to write it that way. This is what you show on
     demo day and what you talk about in an interview. -->

```java

```

## Future Work

<!-- What you would add or fix next, one bullet each. Unfinished bonuses belong here. -->

- 
- 

## Resources

<!-- What helped you: the workbook, the week's hub pages, a tutorial, a documentation page. Real links. -->

- Java YearUp Fall 2026 hub: <https://raymaroun.github.io/yearup-java-fall2026/>
- 

## Author

<!-- Your name and, if you like, your GitHub profile link. For a team workshop, one line per person with what each one built. -->

- **Your Name**

## Thanks

<!-- Optional. The people who helped: the instructor, a classmate who debugged with you, a mentor. -->

- Thank you to ... for ...
