package esg.exercise.csvApp;

import esg.exercise.csvApp.dto.Customer;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.stream.Stream;

@Component
public class CsvFileProcessor {

    private final RestTemplate restTemplate;
    private static final String API_ENDPOINT = "http://localhost:8080/api/customer";

    public CsvFileProcessor(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public void processDirectory(String filePath) {
        File csvFile = new File(filePath);

        if (!csvFile.exists()) {
            System.out.println("File not found: " + filePath);
            return;
        }

        if (!csvFile.isFile()) {
            System.out.println("Path is not a file: " + filePath);
            return;
        }

        if (!csvFile.getName().endsWith(".csv")) {
            System.out.println("File is not a CSV file: " + filePath);
            return;
        }

        processCsvFile(csvFile);
    }

    private void processCsvFile(File csvFile) {
        try (BufferedReader reader = new BufferedReader(new FileReader(csvFile))) {
            String line;
            String header = reader.readLine();
            if (header == null) {
                System.out.println("File is empty: " + csvFile.getName());
                return;
            }

            while ((line = reader.readLine()) != null) {
                try {
                    Customer customer = parseCustomerFromCsv(line);
                    postCustomer(customer);
                } catch (Exception e) {
                    System.out.println(e.getMessage());
                }
            }

        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }

    private Customer parseCustomerFromCsv(String line) {
        String[] fields = line.split(",(?=(?:[^\"]*\"[^\"]*\")*[^\"]*$)");

        if (fields.length < 7) {
            throw new IllegalArgumentException("CSV line does not contain all required fields");
        }

        String ref = removeQuotes(fields[0].trim());
        String name = removeQuotes(fields[1].trim());
        String addressLine1 = removeQuotes(fields[2].trim());
        String addressLine2 = removeQuotes(fields[3].trim());
        String county = removeQuotes(fields[4].trim());
        String country = removeQuotes(fields[5].trim());
        String postcode = removeQuotes(fields[6].trim());

        Customer customer = new Customer();
        customer.setRef(ref);
        customer.setName(name);
        customer.setAddressLine1(addressLine1);
        customer.setAddressLine2(addressLine2);
        customer.setCounty(county);
        customer.setCountry(country);
        customer.setPostcode(postcode);

        return customer;
    }

    private String removeQuotes(String value) {
        if (value.startsWith("\"") && value.endsWith("\"")) {
            return value.substring(1, value.length() - 1);
        }
        return value;
    }

    private void postCustomer(Customer customer) {
        try {
            restTemplate.postForObject(API_ENDPOINT, customer, Customer.class);
        } catch (Exception e) {
            throw new RuntimeException("Failed to post customer to API: " + e.getMessage(), e);
        }
    }
}
