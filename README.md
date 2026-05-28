# StoreAPI-RestAssured

Automated REST API Testing Framework built using Java, Rest Assured, TestNG, and Maven for testing the FakeStoreAPI endpoints.

## Project Overview

This project is designed to perform API automation testing on the FakeStore API.

It covers:

* Products APIs
* Users APIs
* Carts APIs
* Login APIs

The framework follows a scalable structure using:

* POJO classes
* Payload generators
* Reusable routes
* Base test setup
* Config management
* TestNG execution

---

## Tech Stack

* Java
* Rest Assured
* TestNG
* Maven
* Faker Library
* Hamcrest Assertions

---

## Project Structure

```text
StoreAPI-RestAssured/
│
├── src/test/java
│   ├── payloads
│   ├── pojo
│   ├── routes
│   ├── testcases
│   └── utils
│
├── logs
├── test-output
├── pom.xml
└── testng.xml
```

---

## Features Implemented

### Product APIs

* Get all products
* Get product by ID
* Get products with limit
* Get sorted products
* Get categories
* Get products by category
* Create product
* Update product
* Delete product

### User APIs

* Get all users
* Get user by ID
* Create user
* Update user
* Delete user

### Cart APIs

* Get all carts
* Get cart by ID
* Get carts by date range
* Get user carts
* Create cart
* Update cart
* Delete cart

### Login APIs

* Valid user login
* Invalid user login validation

---

## Framework Highlights

* Reusable BaseClass setup
* Dynamic payload generation using Faker
* Configurable test data
* Logging support
* POJO serialization/deserialization
* Response validations
* Hamcrest assertions
* Date range validations
* Sorting validations

---

## API Used

Fake Store API:

```text
https://fakestoreapi.com
```

---

## How to Run Tests

### Clone Repository

```bash
git clone https://github.com/Piyush2527/StoreAPI-RestAssured.git
```

### Navigate to Project

```bash
cd StoreAPI-RestAssured
```

### Run Tests Using Maven

```bash
mvn test
```

### Run Specific TestNG Suite

```bash
mvn test -DsuiteXmlFile=testng.xml
```

---

## Maven Dependencies

Key dependencies used:

```xml
<dependency>
    <groupId>io.rest-assured</groupId>
    <artifactId>rest-assured</artifactId>
</dependency>

<dependency>
    <groupId>org.testng</groupId>
    <artifactId>testng</artifactId>
</dependency>

<dependency>
    <groupId>com.github.javafaker</groupId>
    <artifactId>javafaker</artifactId>
</dependency>
```

---

## Author

Piyush

GitHub:
[Piyush2527](https://github.com/Piyush2527?utm_source=chatgpt.com)
