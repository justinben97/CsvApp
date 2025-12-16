# CSV App

A Spring Boot application for managing customer data with MySQL database integration. Can process CSV files from a directory and post them to a REST API.

## Prerequisites

- Java 17
- Maven 3.6
- MySQL 8.0
- Database: `customer_schema` 

## Running the Application

### Build the Project

```bash
mvn clean install -DskipTests
```


The application will start on `http://localhost:8080`

### Process CSV File

```bash
java -jar target/csvApp-0.0.1-SNAPSHOT.jar example_customers.csv
```

### Run the Server

```bash
java -jar target/csvApp-0.0.1-SNAPSHOT.jar```     
```

The application will:
1. Start the server on port 8080
2. Read the specified CSV file (skipping the header row)
3. Parse each row and post to the REST API
4. Exit after processing

## CSV File Format

Expected CSV data
```csv
ref,name,addressLine1,addressLine2,county,country,postcode
CUST001, Justin Benny,123 Main Street,Apt 4,Devon,UK,EX1 1AA
CUST002,Jane Smith,456 Oak Lane,Unit 2,Cornwall,UK,EX2 2BB
```

## API Endpoints

### Save a Customer (POST)

```
curl -X POST http://localhost:8080/api/customer \
  -H "Content-Type: application/json" \
  -d '{
    "ref": "CUST001",
    "name": "Justin Benny",
    "addressLine1": "Apt 4",
    "addressLine2": "123 Main Street",
    "county": "Devon",
    "country": "UK",
    "postcode": "EX1 1AA"
  }'
```

### Get a Customer by ref (GET)
```
curl http://localhost:8080/api/customer/CUST001
```

## Configuration

Database credentials are configured in `src/main/resources/application.properties`:

- **URL**: `jdbc:mysql://localhost:3306/customer_schema`
- **Table**: `customer`
- **Username**: `root`
- **Password**: `Chorley2025!`



