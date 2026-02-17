package com.carbooking.service;

import com.carbooking.model.Customer;
import com.carbooking.repository.CustomerRepository;

import java.util.List;

public class CustomerService {

    private CustomerRepository customerRepository = new CustomerRepository();

    public void addCustomer(Customer customer) {
        // Business Validations
        if (customer.getAge() < 18) {
            System.out.println("Customer must be above 18.");
            return;
        }

        if (customer.getPhoneNumber() == null || customer.getPhoneNumber().length() != 10) {
            System.out.println("Phone number must be 10 digits.");
            return;
        }

        customerRepository.addCustomer(customer);
        System.out.println("Customer added successfully!");
    }

    public List<Customer> getAllCustomers() {
        return customerRepository.getAllCustomers();
    }

    public Customer getCustomerById(int id) {
        return customerRepository.getCustomerById(id);
    }

    public void updateCustomer(Customer customer) {
        Customer existing = customerRepository.getCustomerById(customer.getCustomerId());
        if (existing == null) {
            System.out.println("Customer not found!");
            return;
        }
        customerRepository.updateCustomer(customer);
        System.out.println("Customer updated successfully!");
    }

    public void deleteCustomer(int id) {
        Customer existing = customerRepository.getCustomerById(id);
        if (existing == null) {
            System.out.println("Customer not found!");
            return;
        }
        customerRepository.deleteCustomer(id);
        System.out.println("Customer deleted successfully!");
    }
}