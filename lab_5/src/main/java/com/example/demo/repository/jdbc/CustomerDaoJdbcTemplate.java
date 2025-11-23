package com.example.demo.repository.jdbc;

import com.example.demo.model.Customer;
import com.example.demo.repository.CustomerDao;
import lombok.RequiredArgsConstructor;

import org.springframework.context.annotation.Primary;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.sql.PreparedStatement;
import java.sql.Statement;
import java.util.List;
import java.util.Optional;

@Repository
@Primary
@RequiredArgsConstructor
public class CustomerDaoJdbcTemplate implements CustomerDao {

    private final JdbcTemplate jdbcTemplate;

    @Override
    public Integer create(Customer customer) {
        String sql = "INSERT INTO customers(name, email) VALUES (?, ?)";
        KeyHolder keyHolder = new GeneratedKeyHolder();

        jdbcTemplate.update(con -> {
            PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            ps.setString(1, customer.getName());
            ps.setString(2, customer.getEmail());
            return ps;
        }, keyHolder);

        return keyHolder.getKey().intValue();
    }

    @Override
    public Optional<Customer> read(Integer id) {
        String sql = "SELECT id, name, email FROM customers WHERE id = ?";
        List<Customer> list = jdbcTemplate.query(
                sql,
                new BeanPropertyRowMapper<>(Customer.class),
                id
        );
        return list.stream().findFirst();
    }

    @Override
    public List<Customer> findAll() {
        return jdbcTemplate.query(
                "SELECT id, name, email FROM customers",
                new BeanPropertyRowMapper<>(Customer.class)
        );
    }

    @Override
    public List<Customer> findByName(String name) {
        String sql = "SELECT id, name, email FROM customers " +
                     "WHERE LOWER(name) LIKE LOWER(?)";
        return jdbcTemplate.query(
                sql,
                new BeanPropertyRowMapper<>(Customer.class),
                "%" + name + "%"
        );
    }

    @Override
    public int update(Customer customer) {
        String sql = "UPDATE customers SET name = ?, email = ? WHERE id = ?";
        return jdbcTemplate.update(
                sql,
                customer.getName(),
                customer.getEmail(),
                customer.getId()
        );
    }

    @Override
    public int delete(Integer id) {
        return jdbcTemplate.update("DELETE FROM customers WHERE id = ?", id);
    }
}
