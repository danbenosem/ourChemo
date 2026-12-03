# ourChemo Pharmacy Sales System

This project is a small Java service for pharmacy staff. It provides medicine search, login, stock updates when a sale is made, and a history of completed sales. MongoDB stores the data so it remains available after the application stops.

## Requirements

- Java 17
- Maven 3.8 or later
- Docker Desktop or Docker Engine for the local MongoDB container

## Start the application

From the project folder, start MongoDB:

```bash
docker compose up -d
```

Start the Java application in a second terminal:

```bash
mvn spring-boot:run
```

The API runs at `http://localhost:8080`. On its first start, it adds five sample medicines and two sample staff users to MongoDB. It leaves existing data alone.

Sample login details:

| Username | Password |
| --- | --- |
| `staff` | `staff123` |
| `manager` | `manager123` |

These are for local learning only. Passwords are stored as BCrypt hashes. The login endpoint checks the password and returns the staff member's details, but this first version does not issue a session or token, so the other API endpoints are not access-protected yet.

To stop MongoDB:

```bash
docker compose down
```

The database files stay in the Docker volume. To also remove that local data and start over, run `docker compose down -v`.

## MongoDB connection

The default address is `mongodb://localhost:27017/ourchemo`, set in `src/main/resources/application.properties`. To use a different MongoDB server, set `MONGODB_URI` before starting the application:

```bash
MONGODB_URI=mongodb://localhost:27017/ourchemo mvn spring-boot:run
```

MongoDB stores three collections:

- `drugs`: medicine details and current stock
- `users`: pharmacy staff and encoded passwords
- `sales`: completed sales and a snapshot of the medicine names and prices at sale time

## Try the API

Login:

```bash
curl -X POST http://localhost:8080/api/auth/login \
  -H 'Content-Type: application/json' \
  -d '{"username":"staff","password":"staff123"}'
```

Find medicines by brand or generic name:

```bash
curl 'http://localhost:8080/api/drugs?search=para'
```

View one medicine using its MongoDB ID from the search result:

```bash
curl http://localhost:8080/api/drugs/MEDICINE_ID
```

Create a sale using the user's ID from the login response and a medicine ID from search:

```bash
curl -X POST http://localhost:8080/api/sales \
  -H 'Content-Type: application/json' \
  -d '{"userId":"USER_ID","items":[{"drugId":"MEDICINE_ID","quantity":2}]}'
```

View completed sales:

```bash
curl http://localhost:8080/api/sales
```

The unit prices and sale totals are whole Nigerian Naira values. A sale is rejected if the medicine is missing, a requested quantity is not positive, or stock is too low. Each medicine can be included once per sale. The service checks every item before it updates any stock.

## How the code is arranged

```text
HTTP request
    ↓
controllers       receive requests and return responses
    ↓
services          check login, stock, and sale rules
    ↓
data.repositories MongoDB repository interfaces
    ↓
data.models       objects stored in MongoDB
```

The controllers are small and pass work to service classes. The service classes contain the rules for each operation. Repository interfaces provide the data access methods, and Spring Data MongoDB supplies their implementation at runtime. DTO classes describe the login and sale requests, so clients do not have to send internal model objects.

Important classes:

- `Main`: starts the application.
- `AuthController` and `AuthService`: accept login details and compare the password hash.
- `DrugController` and `DrugService`: search for and view medicines.
- `SalesController` and `SalesService`: create sales, reduce stock, and list sales.
- `DrugRepository`, `UserRepository`, and `DispensedDrugsRepository`: connect the services to MongoDB.
- `SampleDataLoader`: adds the sample records to empty collections.
- `ApiExceptionHandler`: turns expected application errors into readable HTTP error responses.

The main data classes relate as follows:

```mermaid
classDiagram
    class Drug {
        String id
        String name
        String brand
        int price
        int stockQuantity
    }
    class User {
        String id
        String username
        String password
    }
    class Sale {
        String id
        String processedByUserId
        int totalPrice
    }
    class SaleItem {
        String drugId
        int quantity
        int sellingPrice
        int lineTotal
    }
    Sale "1" *-- "1..*" SaleItem : contains
    Sale ..> User : processed by
    SaleItem ..> Drug : stores medicine details
```

## Maven dependencies

The dependencies are listed directly in `pom.xml` so it is clear what the project uses:

- `spring-boot-starter-web` provides HTTP controllers and JSON request/response handling.
- `spring-boot-starter-data-mongodb` provides MongoDB connections and repository support.
- `spring-security-crypto` provides BCrypt password hashing without adding the full Spring Security login setup.
- `spring-boot-starter-test` provides JUnit 5 and Mockito for unit tests.

Maven downloads the dependency jars and keeps them in its local cache. The Spring Boot parent in `pom.xml` supplies compatible versions for the listed dependencies. There is no generated wrapper or code generator in this project.

## Run the unit tests

```bash
mvn test
```

The tests cover sale totals, stock reduction, insufficient stock, and preserving the price recorded at sale time. They are unit tests using mocked repositories; they do not start MongoDB or test a live database connection.

The sale flow checks all requested medicines before it starts changing stock. This version does not use a MongoDB transaction across the stock updates and sale record. A database failure while saving could leave a partly updated sale, so transactions should be added before using this for real pharmacy work.

## Current scope

This first service version covers staff login checks, medicine search and details, multi-item sales, stock reduction, sale recording, and viewing sales. It does not include prescriptions, patient records, suppliers, expiry alerts, payment processing, or a web page. The original Phase 1 document called for an in-memory console program; this project uses its pharmacy requirements and layered design, with the requested Spring Boot API and MongoDB storage in place of the console and in-memory storage.
