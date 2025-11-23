INSERT INTO customers(name, email) VALUES
 (N'Ivan', N'ivan@gmail.com'),
 (N'Petro', N'petro@gmail.com');

INSERT INTO orders(customer_id, amount) VALUES
 (1, 120.50),
 (1, 340.00),
 (2, 99.99);
GO
