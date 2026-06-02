package com.rms.controller;

import com.rms.dto.OrderRequest;
import com.rms.dto.OrderResponse;
import com.rms.dto.OrderStatusRequest;
import com.rms.service.OrderService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/orders")
public class OrderController {
    private final OrderService orderService;
    public OrderController(OrderService orderService) { this.orderService = orderService; }

    @GetMapping
    public ResponseEntity<List<OrderResponse>> getAll(@RequestParam(required = false) String status) {
        return ResponseEntity.ok(status != null ? orderService.getByStatus(status) : orderService.getAll());
    }

    @GetMapping("/my")
    public ResponseEntity<List<OrderResponse>> getMyOrders(Authentication auth) {
        return ResponseEntity.ok(orderService.getByCustomerEmail(auth.getName()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<OrderResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(orderService.getById(id));
    }

    @PostMapping
    public ResponseEntity<OrderResponse> create(@Valid @RequestBody OrderRequest req, Authentication auth) {
        String email = auth != null ? auth.getName() : null;
        return ResponseEntity.status(HttpStatus.CREATED).body(orderService.create(req, email));
    }

    @PutMapping("/{id}/status")
    public ResponseEntity<OrderResponse> updateStatus(@PathVariable Long id,
            @Valid @RequestBody OrderStatusRequest req) {
        return ResponseEntity.ok(orderService.updateStatus(id, req));
    }
}
