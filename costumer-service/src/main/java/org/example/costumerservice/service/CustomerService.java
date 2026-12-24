package org.example.costumerservice.service;

import org.example.costumerservice.entities.Customer;
import org.example.costumerservice.repository.CustomerRepository;
import org.springframework.ai.mcp.annotation.McpTool;
import org.springframework.ai.mcp.annotation.McpToolParam;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomerService {

    private CustomerRepository customerRepository;

    public CustomerService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }
    @McpTool(description="find all Customers")
    public List<Customer> getAllCustomer() {
        return customerRepository.findAll();
    }

    @McpTool(description="find all Customer by id")
    public Customer findCustomerById(@McpToolParam(description = "Customer by id") long id) {
        return customerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("customer not found :("));
    }

    @McpTool(description="new Customer")
    public Customer saveCustomer(@McpToolParam(description="the Customer to save (name,email)") Customer customer)
    {
        return customerRepository.save(customer);
    }
}