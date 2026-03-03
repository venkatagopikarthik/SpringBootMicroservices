package com.orderservice.OrderService.dto;

import java.math.BigDecimal;

public class CreateOrderRequest { //this dto class is because we only need this details from user no
    // need of id,status and date for security we use this class and it will communicate with service
    private String skuCode;
    private int quantity;
    private BigDecimal price;
    private String customerEmail;

    public CreateOrderRequest(String skuCode, int quantity, BigDecimal price, String customerEmail) {
        this.skuCode = skuCode;
        this.quantity = quantity;
        this.price = price;
        this.customerEmail = customerEmail;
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

    @Override
    public String toString() {
        return "CreateOrderRequest{" +
                "skuCode='" + skuCode + '\'' +
                ", quantity=" + quantity +
                ", price=" + price +
                ", customerEmail='" + customerEmail + '\'' +
                '}';
    }
}
