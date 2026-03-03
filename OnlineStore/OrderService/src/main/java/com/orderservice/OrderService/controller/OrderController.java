package com.orderservice.OrderService.controller;

import com.orderservice.OrderService.dto.CreateOrderRequest;
import com.orderservice.OrderService.model.Order;
import com.orderservice.OrderService.model.OrderStatus;
import com.orderservice.OrderService.repository.OrderRepository;
import com.orderservice.OrderService.service.OrderService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/orders")
@Slf4j
public class OrderController {

    private final OrderService orderService;
    private final OrderRepository orderRepository;

    public OrderController(OrderService orderService, OrderRepository orderRepository) {
        this.orderService = orderService;
        this.orderRepository = orderRepository;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ResponseEntity<Order> placeOrder(@RequestBody CreateOrderRequest createOrderRequest){
        Order order=orderService.placeOrder(createOrderRequest);
        if((order.getStatus()== OrderStatus.OUT_OF_STOCK)){
            return  ResponseEntity.status(HttpStatus.CONFLICT).body(order);
        }
        return  ResponseEntity.status(HttpStatus.CREATED).body(order);
    }
    @GetMapping
    public List<Order> getAllOrders(){
        return orderRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Order> getOrderById(@PathVariable Long id){
        return orderRepository.findById(id)
                .map(ResponseEntity::ok)
               .orElse(ResponseEntity.notFound().build());
    }

}
