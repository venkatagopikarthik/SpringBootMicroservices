package com.orderservice.OrderService.service;

import com.orderservice.OrderService.client.InventoryClient;
import com.orderservice.OrderService.dto.CreateOrderRequest;
import com.orderservice.OrderService.model.Order;
import com.orderservice.OrderService.model.OrderStatus;
import com.orderservice.OrderService.repository.OrderRepository;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
//@Slf4j
public class OrderService {
    private final OrderRepository orderRepository;
    private final InventoryClient inventoryClient;
Logger log= LoggerFactory.getLogger(OrderService.class);
    public OrderService(OrderRepository orderRepository, InventoryClient inventoryClient) {
        this.orderRepository = orderRepository;
        this.inventoryClient = inventoryClient;
    }
    public Order placeOrder(CreateOrderRequest request){
        log.info("*************** new order");
        log.info("Customer : {} | SKU {} | QTY: {}",request.getCustomerEmail(),request.getSkuCode(),request.getQuantity());
        // step 1: check invenory(synchronous rest call
        log.info("Step1 : checking inventory");
        boolean inStock=inventoryClient.checkAndReserve(request.getSkuCode(),request.getQuantity());

        if(!inStock){
            //save the order so the customer can see it in thier history
            Order failedOrder = new Order(
                   // "Mobile Order",
                    "",
                    "ORD-" + System.currentTimeMillis(),
                    request.getSkuCode(),
                    request.getQuantity(),
                    request.getPrice(),
                    request.getCustomerEmail()
            );

            orderRepository.save(failedOrder);
            log.info("order out of stock");
            return failedOrder;

        }

        //step 2: save the order to our database
        log.info("step 2: Inventory confirmed, saving order... ");
        Order order = orderRepository. save(Order.builder()
                .orderNumber("ORD-"+System.currentTimeMillis())
                . skuCode (request.getSkuCode())
                .quantity(request.getQuantity())
                .price(request.getPrice())
                .customerEmail(request.getCustomerEmail())
                .status(OrderStatus.PLACED)
                .createdAt(LocalDateTime.now())
                .build());
        log.info("Order saved {}", order.getOrderNumber());
        return order;
    }
}
