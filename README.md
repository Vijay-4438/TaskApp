->Task Application

This is a Spring Boot project for managing products. You can add products, view all products, search by name, filter by category, sort by price, and calculate the total inventory value.

->Features

Add new products

View all products

Search products by name

Filter products by category

Sort products by price

Calculate inventory value

->Endpoints

POST /products
Add a new product by sending JSON in the request body.

GET /products
Get a list of all products.

GET /products/search?name={name}
Search products by name.

GET /products/category/{category}
Filter products by category.

GET /products/sort/price
Get products sorted by price.

GET /products/inventory/value
Get the total value of all products in stock.

->Sample JSON for adding a product

{
"partNumber": "PN-12345",
"partName": "Brake Pad",
"category": "Automotive",
"price": 199.99,
"stock": 10
}

->H2 Database Console

URL: http://localhost:8082/h2-console

JDBC URL: jdbc:h2:mem:product

Username: sa

Password: leave blank