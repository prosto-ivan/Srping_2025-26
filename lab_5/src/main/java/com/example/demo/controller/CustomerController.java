package com.example.demo.controller;

import com.example.demo.model.Customer;
import com.example.demo.model.Order;
import com.example.demo.service.CustomerService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/customers")
@RequiredArgsConstructor
public class CustomerController {

    private final CustomerService customerService;

    @Operation(
            summary = "Отримати всіх клієнтів",
            description = "Повертає список усіх клієнтів з бази даних"
    )
    @ApiResponse(
            responseCode = "200",
            description = "Список клієнтів отримано успішно",
            content = @Content(schema = @Schema(implementation = Customer.class))
    )
    @GetMapping
    public List<Customer> getAll() {
        return customerService.getAll();
    }

    @Operation(
            summary = "Отримати клієнта за ID",
            description = "Повертає одного клієнта за його ідентифікатором"
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Клієнта знайдено"),
            @ApiResponse(responseCode = "404", description = "Клієнта не знайдено")
    })
    @GetMapping("/{id}")
    public Customer getById(@PathVariable Integer id) {
        return customerService.getById(id);
    }

    @Operation(
            summary = "Пошук клієнтів за імʼям",
            description = "Повертає всіх клієнтів, чиє імʼя містить переданий рядок"
    )
    @ApiResponse(responseCode = "200", description = "Результат пошуку")
    @GetMapping("/search")
    public List<Customer> searchByName(@RequestParam String name) {
        return customerService.findByName(name);
    }

    @Operation(
            summary = "Створити нового клієнта",
            description = "Створює нового клієнта в базі. ID генерується автоматично."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Клієнта створено успішно",
                    content = @Content(schema = @Schema(implementation = Customer.class)))
    })
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Customer create(@RequestBody Customer customer) {
        customer.setId(null);
        return customerService.createCustomer(customer);
    }

     @Operation(
            summary = "Створити клієнта разом з першим замовленням",
            description = "Транзакційна операція: створює клієнта і перше замовлення. " +
                          "У разі помилки весь запис буде відмінено."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Клієнта і замовлення створено"),
            @ApiResponse(responseCode = "400", description = "Невірні дані запиту")
    })
    @PostMapping("/with-order")
    @ResponseStatus(HttpStatus.CREATED)
    public Customer createWithOrder(@RequestBody CustomerWithOrderRequest request) {
        Customer customer = request.customer();
        Order order = request.order();
        customer.setId(null);
        order.setId(null);
        return customerService.createCustomerWithFirstOrder(customer, order);
    }

    @Operation(
            summary = "Оновити дані клієнта",
            description = "Оновлює імʼя та email клієнта за його ID"
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Клієнта оновлено"),
            @ApiResponse(responseCode = "404", description = "Клієнта не знайдено")
    })
    @PutMapping("/{id}")
    public Customer update(@PathVariable Integer id,
                           @RequestBody Customer customer) {
        customer.setId(id);
        return customerService.updateCustomer(customer);
    }

    @Operation(
            summary = "Видалити клієнта",
            description = "Видаляє клієнта за його ID"
    )
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Клієнта видалено"),
            @ApiResponse(responseCode = "404", description = "Клієнта не знайдено")
    })
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Integer id) {
        customerService.deleteCustomer(id);
    }

    public record CustomerWithOrderRequest(
            Customer customer,
            Order order
    ) { }
}
