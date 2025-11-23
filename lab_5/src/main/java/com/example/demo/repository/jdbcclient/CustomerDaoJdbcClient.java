package com.example.demo.repository.jdbcclient;

import com.example.demo.model.Customer;
import com.example.demo.repository.CustomerDao;
import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class CustomerDaoJdbcClient implements CustomerDao {

    private final JdbcClient jdbcClient;

    @Override
    public Integer create(Customer customer) {
        // SQL Server сам генерує IDENTITY, але для повернення ключа можна використати output
        String sql = "INSERT INTO customers(name, email) OUTPUT INSERTED.id VALUES (:name, :email)";

        return jdbcClient.sql(sql)
                .param("name", customer.getName())
                .param("email", customer.getEmail())
                .query(Integer.class)
                .single();
    }

    @Override
    public Optional<Customer> read(Integer id) {
        String sql = "SELECT id, name, email FROM customers WHERE id = :id";
        return jdbcClient.sql(sql)
                .param("id", id)
                .query(Customer.class)
                .optional();
    }

    @Override
    public List<Customer> findAll() {
        return jdbcClient.sql("SELECT id, name, email FROM customers")
                .query(Customer.class)
                .list();
    }

    @Override
    public List<Customer> findByName(String name) {
        String sql = "SELECT id, name, email FROM customers " +
                     "WHERE LOWER(name) LIKE LOWER(:name)";
        return jdbcClient.sql(sql)
                .param("name", "%" + name + "%")
                .query(Customer.class)
                .list();
    }

    @Override
    public int update(Customer customer) {
        String sql = "UPDATE customers SET name = :name, email = :email WHERE id = :id";
        return jdbcClient.sql(sql)
                .param("name", customer.getName())
                .param("email", customer.getEmail())
                .param("id", customer.getId())
                .update();
    }

    @Override
    public int delete(Integer id) {
        String sql = "DELETE FROM customers WHERE id = :id";
        return jdbcClient.sql(sql)
                .param("id", id)
                .update();
    }
}
