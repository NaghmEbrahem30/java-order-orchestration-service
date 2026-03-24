package com.naghm.orders.service;

import com.naghm.orders.api.dto.CreateOrderRequest;
import com.naghm.orders.domain.Order;
import com.naghm.orders.domain.OrderStatus;
import com.naghm.orders.infra.OrderRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.Collection;

@Service
public class OrderService {
    private final OrderRepository repository;

    public OrderService(OrderRepository repository) {
        this.repository = repository;
    }

    public Order create(CreateOrderRequest request) {
        Order order = new Order(request.customerId(), request.sku(), request.quantity());
        return repository.save(order);
    }

    public Order advance(String id) {
        Order order = repository.findById(id).orElseThrow();
        switch (order.getStatus()) {
            case CREATED -> order.setStatus(OrderStatus.VALIDATED);
            case VALIDATED -> {
                order.setTotalPrice(BigDecimal.valueOf(order.getQuantity() * 19.99));
                order.setStatus(OrderStatus.PRICED);
            }
            case PRICED -> order.setStatus(OrderStatus.FULFILLMENT_REQUESTED);
            case FULFILLMENT_REQUESTED -> order.setStatus(OrderStatus.COMPLETED);
            case COMPLETED -> {
                return order;
            }
        }
        return repository.save(order);
    }

    public Order getById(String id) {
        return repository.findById(id).orElseThrow();
    }

    public Collection<Order> list() {
        return repository.findAll();
    }
}
