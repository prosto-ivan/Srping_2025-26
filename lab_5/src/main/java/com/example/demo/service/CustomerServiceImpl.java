package com.example.demo.service;

import com.example.demo.model.Customer;
import com.example.demo.model.Order;
import com.example.demo.repository.CustomerDao;
import com.example.demo.repository.OrderDao;
import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;


import java.util.List;

@Service
@RequiredArgsConstructor
public class CustomerServiceImpl implements CustomerService {

    private final CustomerDao customerDao;
    private final OrderDao orderDao;

    @Override
    public Customer createCustomer(Customer customer) {
        Integer id = customerDao.create(customer);
        return customerDao.read(id).orElseThrow();
    }

    @Override
    @Transactional
    public Customer createCustomerWithFirstOrder(Customer customer, Order order) {
        validateCustomerAndOrder(customer, order); // 🔹 перевірка перед роботою з БД
    
        Integer customerId = customerDao.create(customer);
        order.setCustomerId(customerId);
        orderDao.create(order);

        return customerDao.read(customerId).orElseThrow();
    }

    private void validateCustomerAndOrder(Customer customer, Order order) {
        if (customer == null) {
            throw new IllegalArgumentException("Customer is required");
        }
        if (customer.getName() == null || customer.getName().isBlank()) {
            throw new IllegalArgumentException("Customer name is required");
        }
        if (customer.getEmail() == null || customer.getEmail().isBlank()) {
            throw new IllegalArgumentException("Customer email is required");
        }

        if (order == null) {
            throw new IllegalArgumentException("Order is required");
        }
        if (order.getAmount() == null) {
            throw new IllegalArgumentException("Order amount is required");
        }
        if (order.getAmount() <= 0) {
            throw new IllegalArgumentException("Order amount must be > 0");
        }
    }


    @Override
    public List<Customer> getAll() {
        return customerDao.findAll();
    }

    @Override
    public Customer getById(Integer id) {
        return customerDao.read(id).orElseThrow();
    }

    @Override
    public List<Customer> findByName(String name) {
        return customerDao.findByName(name);
    }

    @Override
    public Customer updateCustomer(Customer customer) {
        int updated = customerDao.update(customer);
        if (updated == 0) {
            throw new RuntimeException("Customer with id = " + customer.getId() + " not found");
        }
        return customerDao.read(customer.getId()).orElseThrow();
    }

    @Override
    @Transactional
    public void deleteCustomer(Integer id) {
        orderDao.deleteByCustomerId(id);

        int deleted = customerDao.delete(id);

        if (deleted == 0) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Customer with id = " + id + " not found"
            );
        }
    }
}
