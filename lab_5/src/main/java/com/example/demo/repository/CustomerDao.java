package com.example.demo.repository;

import com.example.demo.model.Customer;

import java.util.List;
import java.util.Optional;

public interface CustomerDao {
    Integer create(Customer customer);
    Optional<Customer> read(Integer id);
    List<Customer> findAll();
    List<Customer> findByName(String name);
    int update(Customer customer);
    int delete(Integer id);
}
