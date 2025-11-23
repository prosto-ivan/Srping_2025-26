package com.example.demo.repository.jdbc;

import com.example.demo.model.Order;
import com.example.demo.repository.OrderDao;
import lombok.RequiredArgsConstructor;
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
@RequiredArgsConstructor
public class OrderDaoJdbcTemplate implements OrderDao {

    private final JdbcTemplate jdbcTemplate;

    @Override
    public Integer create(Order order) {
        String sql = "INSERT INTO orders(customer_id, amount) VALUES (?, ?)";
        KeyHolder keyHolder = new GeneratedKeyHolder();

        jdbcTemplate.update(con -> {
            PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            ps.setInt(1, order.getCustomerId());
            ps.setDouble(2, order.getAmount());
            return ps;
        }, keyHolder);

        return keyHolder.getKey().intValue();
    }

    @Override
    public Optional<Order> read(Integer id) {
        String sql = "SELECT * FROM orders WHERE id = ?";
        List<Order> list = jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(Order.class), id);
        return list.stream().findFirst();
    }

    @Override
    public List<Order> findByCustomerId(Integer customerId) {
        String sql = "SELECT * FROM orders WHERE customer_id = ?";
        return jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(Order.class), customerId);
    }

    @Override
    public int update(Order order) {
        String sql = "UPDATE orders SET amount = ? WHERE id = ?";
        return jdbcTemplate.update(sql, order.getAmount(), order.getId());
    }

    @Override
    public int delete(Integer id) {
        return jdbcTemplate.update("DELETE FROM orders WHERE id = ?", id);
    }

    @Override
    public int deleteByCustomerId(Integer customerId) {
    String sql = "DELETE FROM orders WHERE customer_id = ?";
    return jdbcTemplate.update(sql, customerId);
}

}
