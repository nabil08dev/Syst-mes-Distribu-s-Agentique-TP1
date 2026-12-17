package org.example.costumerservice.service;

import org.example.costumerservice.entities.Customer;
import org.example.costumerservice.repository.CustomerRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomerService {

    private CustomerRepository customerRepository;

    public CustomerService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    public List<Customer> getAllCustomer() {
        return customerRepository.findAll();
    }

    public Customer findCustomerById(long id) {
        return customerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("customer not found :("));
    }

    public Customer saveCustomer(Customer customer) {
        return customerRepository.save(customer);
    }
}