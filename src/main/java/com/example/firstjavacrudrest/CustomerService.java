package com.example.firstjavacrudrest;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

@Service
public class CustomerService {

    private final List<Customer> customers = new ArrayList<>();
    private long nextId = 1;

    public CustomerService() {
        customers.add(new Customer(nextId++, "John", "Smith", "john.smith@example.com"));
        customers.add(new Customer(nextId++, "Anna", "Brown", "anna.brown@example.com"));
    }

    public List<Customer> getAllCustomers(String name) {
        if (name == null || name.trim().isEmpty()) {
            return new ArrayList<>(customers);
        }

        String searchName = name.toLowerCase(Locale.ROOT);
        List<Customer> result = new ArrayList<>();

        for (Customer customer : customers) {
            String fullName = customer.getFirstName() + " " + customer.getLastName();
            if (fullName.toLowerCase(Locale.ROOT).contains(searchName)) {
                result.add(customer);
            }
        }

        return result;
    }

    public Customer getCustomerById(Long id) {
        for (Customer customer : customers) {
            if (customer.getId().equals(id)) {
                return customer;
            }
        }

        throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Customer not found");
    }

    public Customer addCustomer(Customer customer) {
        customer.setId(nextId);
        nextId++;
        customers.add(customer);
        return customer;
    }

    public Customer updateCustomer(Long id, Customer updatedCustomer) {
        Customer customer = getCustomerById(id);
        customer.setFirstName(updatedCustomer.getFirstName());
        customer.setLastName(updatedCustomer.getLastName());
        customer.setEmail(updatedCustomer.getEmail());
        return customer;
    }

    public void deleteCustomer(Long id) {
        Customer customer = getCustomerById(id);
        customers.remove(customer);
    }
}
