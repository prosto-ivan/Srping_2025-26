package com.example.demo.service;

import com.example.demo.model.Customer;
import com.example.demo.model.Order;

import java.util.List;

public interface CustomerService {
    Customer createCustomer(Customer customer);
    Customer createCustomerWithFirstOrder(Customer customer, Order order); // транзакційний
    List<Customer> getAll();
    Customer getById(Integer id);
    List<Customer> findByName(String name);
    Customer updateCustomer(Customer customer);
    void deleteCustomer(Integer id);
}
