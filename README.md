# CSV App

A Spring Boot application for managing customer data with MySQL database integration.


## Running the Application

### Build the Project

 mvn clean install -DskipTests

### Start the Application

java -jar target/csvApp-0.0.1-SNAPSHOT.jar


The application will start on `http://localhost:8080`

## API Endpoints

### Save a Customer (POST)

```bash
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

## Configuration

Database credentials are configured in `src/main/resources/application.properties`:

- **URL**: `jdbc:mysql://localhost:3306/customer_schema`
- **Username**: `root`
- **Password**: `Chorley2025!`


