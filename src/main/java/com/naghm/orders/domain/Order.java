package com.naghm.orders.domain;

import java.math.BigDecimal;
import java.util.UUID;

public class Order {
    private final String id;
    private final String customerId;
    private final String sku;
    private final int quantity;
    private BigDecimal totalPrice;
    private OrderStatus status;

    public Order(String customerId, String sku, int quantity) {
        this.id = UUID.randomUUID().toString();
        this.customerId = customerId;
        this.sku = sku;
        this.quantity = quantity;
        this.status = OrderStatus.CREATED;
        this.totalPrice = BigDecimal.ZERO;
    }

    public String getId() { return id; }
    public String getCustomerId() { return customerId; }
    public String getSku() { return sku; }
    public int getQuantity() { return quantity; }
    public BigDecimal getTotalPrice() { return totalPrice; }
    public OrderStatus getStatus() { return status; }
    public void setTotalPrice(BigDecimal totalPrice) { this.totalPrice = totalPrice; }
    public void setStatus(OrderStatus status) { this.status = status; }
}
