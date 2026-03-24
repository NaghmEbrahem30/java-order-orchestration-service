package com.naghm.orders.api;

import com.naghm.orders.api.dto.CreateOrderRequest;
import com.naghm.orders.domain.Order;
import com.naghm.orders.service.OrderService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;

@RestController
@RequestMapping("/api/orders")
public class OrderController {
    private final OrderService service;

    public OrderController(OrderService service) {
        this.service = service;
    }

    @PostMapping
    public Order create(@RequestBody @Valid CreateOrderRequest request) {
        return service.create(request);
    }

    @PostMapping("/{id}/advance")
    public Order advance(@PathVariable String id) {
        return service.advance(id);
    }

    @GetMapping("/{id}")
    public Order get(@PathVariable String id) {
        return service.getById(id);
    }

    @GetMapping
    public Collection<Order> list() {
        return service.list();
    }
}
