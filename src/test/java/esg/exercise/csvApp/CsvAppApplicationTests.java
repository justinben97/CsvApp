package esg.exercise.csvApp;

import esg.exercise.csvApp.dto.Customer;
import esg.exercise.csvApp.repository.CustomerRepository;
import esg.exercise.csvApp.service.CustomerService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class CsvAppApplicationTests {

	@Autowired
	private CustomerRepository customerRepository;

	@Autowired
	private CustomerService customerService;

	@BeforeEach
	void setUp() {
		customerRepository.deleteAll();
	}


	@Test
	void testPostCustomerSuccessfully() {
		Customer customer = new Customer();
		customer.setRef("CUST001");
		customer.setName("Justin Benny");
		customer.setAddressLine1("123 Main St");
		customer.setAddressLine2("Apt 1");
		customer.setCounty("Devon");
		customer.setCountry("UK");
		customer.setPostcode("EX1 1AA");

		Customer saved = customerRepository.save(customer);
		
		assertNotNull(saved);
		assertEquals("CUST001", saved.getRef());
		assertEquals("Justin Benny", saved.getName());
	}

	@Test
	void testGetCustomerByRefSuccessfully() {
		Customer customer = new Customer();
		customer.setRef("CUST002");
		customer.setName("Jane Smith");
		customer.setAddressLine1("456 Oak Ave");
		customer.setAddressLine2("Suite 200");
		customer.setCounty("Cornwall");
		customer.setCountry("UK");
		customer.setPostcode("TR1 1AA");
		customerRepository.save(customer);

		var found = customerRepository.findByRef("CUST002");
		
		assertTrue(found.isPresent());
		assertEquals("CUST002", found.get().getRef());
		assertEquals("Jane Smith", found.get().getName());
	}

	@Test
	void testGetCustomerByRefNotFound() {
		var found = customerRepository.findByRef("NONEXISTENT");
		
		assertFalse(found.isPresent());
	}

	@Test
	void testPostMultipleCustomers() {
		Customer customer1 = new Customer();
		customer1.setRef("CUST003");
		customer1.setName("Alice Johnson");
		customer1.setAddressLine1("789 Elm St");
		customer1.setAddressLine2("");
		customer1.setCounty("Somerset");
		customer1.setCountry("UK");
		customer1.setPostcode("BA1 1AA");

		Customer customer2 = new Customer();
		customer2.setRef("CUST004");
		customer2.setName("Bob Williams");
		customer2.setAddressLine1("321 Pine Rd");
		customer2.setAddressLine2("");
		customer2.setCounty("Dorset");
		customer2.setCountry("UK");
		customer2.setPostcode("DT1 1AA");

		customerRepository.save(customer1);
		customerRepository.save(customer2);

		assertEquals(2, customerRepository.count());
	}

	@Test
	void testCustomerServiceSaveAndRetrieve() {
		Customer customer = new Customer();
		customer.setRef("CUST005");
		customer.setName("Charlie Brown");
		customer.setAddressLine1("555 Birch Ln");
		customer.setAddressLine2("Flat 5");
		customer.setCounty("Wiltshire");
		customer.setCountry("UK");
		customer.setPostcode("SN1 1AA");

		customerService.saveCustomer(customer);
		Customer retrieved = customerService.getCustomerByRef("CUST005");

		assertNotNull(retrieved);
		assertEquals("Charlie Brown", retrieved.getName());
		assertEquals("Wiltshire", retrieved.getCounty());
	}

	@Test
	void testPostCustomerWithAllFields() {
		Customer customer = new Customer();
		customer.setRef("CUST006");
		customer.setName("Diana Prince");
		customer.setAddressLine1("999 Wonder Way");
		customer.setAddressLine2("Building A");
		customer.setCounty("Devon");
		customer.setCountry("UK");
		customer.setPostcode("EX2 2AA");

		Customer saved = customerRepository.save(customer);
		
		assertEquals("999 Wonder Way", saved.getAddressLine1());
		assertEquals("Building A", saved.getAddressLine2());
		assertEquals("Devon", saved.getCounty());
		assertEquals("UK", saved.getCountry());
		assertEquals("EX2 2AA", saved.getPostcode());
	}

	@Test
	void testRepositoryFindByRef() {
		Customer customer = new Customer();
		customer.setRef("CUST007");
		customer.setName("Eve Adams");
		customer.setAddressLine1("111 Apple Ave");
		customer.setAddressLine2("");
		customer.setCounty("Hampshire");
		customer.setCountry("UK");
		customer.setPostcode("SO1 1AA");
		customerRepository.save(customer);

		var found = customerRepository.findByRef("CUST007");
		
		assertTrue(found.isPresent());
		assertEquals("Eve Adams", found.get().getName());
	}

	@Test
	void testCustomerUniqueRefConstraint() {
		Customer customer1 = new Customer();
		customer1.setRef("CUST009");
		customer1.setName("Grace Lee");
		customer1.setAddressLine1("333 Cedar Rd");
		customer1.setAddressLine2("");
		customer1.setCounty("Surrey");
		customer1.setCountry("UK");
		customer1.setPostcode("CR1 1AA");

		customerRepository.save(customer1);

		Customer customer2 = new Customer();
		customer2.setRef("CUST009");
		customer2.setName("Henry Jones");
		customer2.setAddressLine1("444 Oak St");
		customer2.setAddressLine2("");
		customer2.setCounty("Kent");
		customer2.setCountry("UK");
		customer2.setPostcode("ME1 1AA");

		assertThrows(Exception.class, () -> customerRepository.save(customer2));
	}
    
}
