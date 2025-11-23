package com.example.demo.repository;

import com.example.demo.model.Order;

import java.util.List;
import java.util.Optional;

public interface OrderDao {
    Integer create(Order order);
    Optional<Order> read(Integer id);
    List<Order> findByCustomerId(Integer customerId);
    int update(Order order);
    int delete(Integer id);
    int deleteByCustomerId(Integer customerId);

}
