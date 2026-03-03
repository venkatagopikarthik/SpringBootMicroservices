package com.orderservice.OrderService.event;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class OrderPlacedEvent {
    private Long orderId;
    private String orderNumber;
    private String skuCode;
    private int quantity;
    private BigDecimal price;
    private String customerEmail;
    private LocalDateTime placedAt;
   public OrderPlacedEvent(){}
    public OrderPlacedEvent(Long orderId, String orderNumber, String skuCode, int quantity, BigDecimal price, String customerEmail, LocalDateTime placedAt) {
        this.orderId = orderId;
        this.orderNumber = orderNumber;
        this.skuCode = skuCode;
        this.quantity = quantity;
        this.price = price;
        this.customerEmail = customerEmail;
        this.placedAt = placedAt;
    }

    public Long getOrderId() {
        return orderId;
    }

    public void setOrderId(Long orderId) {
        this.orderId = orderId;
    }

    public String getOrderNumber() {
        return orderNumber;
    }

    public void setOrderNumber(String orderNumber) {
        this.orderNumber = orderNumber;
    }

    public String getSkuCode() {
        return skuCode;
    }

    public void setSkuCode(String skuCode) {
        this.skuCode = skuCode;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public String getCustomerEmail() {
        return customerEmail;
    }

    public void setCustomerEmail(String customerEmail) {
        this.customerEmail = customerEmail;
    }

    public LocalDateTime getPlacedAt() {
        return placedAt;
    }

    public void setPlacedAt(LocalDateTime placedAt) {
        this.placedAt = placedAt;
    }

    @Override
    public String toString() {
        return "OrderPlacedEvent{" +
                "orderId=" + orderId +
                ", orderNumber='" + orderNumber + '\'' +
                ", skuCode='" + skuCode + '\'' +
                ", quantity=" + quantity +
                ", price=" + price +
                ", customerEmail='" + customerEmail + '\'' +
                ", placedAt=" + placedAt +
                '}';
    }
}
