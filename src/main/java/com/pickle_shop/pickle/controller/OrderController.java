package com.pickle_shop.pickle.controller;

import com.pickle_shop.pickle.dto.OrderRequest;
import com.pickle_shop.pickle.model.OrderEntity;
import com.pickle_shop.pickle.model.OrderStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.pickle_shop.pickle.service.OrderService;


@RestController
@CrossOrigin(origins = "http://localhost:3000")
@RequestMapping("/api/orders")

public class OrderController {


    private final OrderService orderService;
    public OrderController(OrderService orderService) { this.orderService = orderService; }

    @PostMapping
    public ResponseEntity<OrderEntity> placeOrder(@RequestBody OrderRequest req) {
        OrderEntity saved = orderService.placeOrder(req);
        return ResponseEntity.ok(saved);
    }

    @PutMapping("/{id}/status/{status}")
    public ResponseEntity<?> updateStatus(
            @PathVariable Long id,
            @PathVariable OrderStatus status) {

        OrderEntity updated = orderService.updateOrderStatus(id, status);
        return ResponseEntity.ok(updated);
    }

}
