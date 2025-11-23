package com.example.demo.model;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class Order {
    private Integer id;
    private Integer customerId;
    private Double amount;
    private LocalDateTime createdAt;
}
