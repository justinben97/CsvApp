package esg.exercise.csvApp.service;

import esg.exercise.csvApp.dto.Customer;
import esg.exercise.csvApp.repository.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CustomerService {

    private final CustomerRepository customerRepository;

    @Autowired
    public CustomerService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    public Customer saveCustomer(Customer customer) {
        return customerRepository.save(customer);
    }

    public Customer getCustomerByRef(String ref) {
        return customerRepository.findByRef(ref).orElse(null);
    }
}
