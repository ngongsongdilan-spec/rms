package com.rms.service;

import com.rms.dto.*;
import com.rms.enums.OrderStatus;
import com.rms.exception.ResourceNotFoundException;
import com.rms.model.*;
import com.rms.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class OrderService {
    private final OrderRepository orderRepo;
    private final MenuRepository menuRepo;

    public OrderService(OrderRepository orderRepo, MenuRepository menuRepo) {
        this.orderRepo = orderRepo; this.menuRepo = menuRepo;
    }

    public List<OrderResponse> getAll() {
        return orderRepo.findAll().stream().map(this::toResponse).collect(Collectors.toList());
    }

    public OrderResponse getById(Long id) {
        Order o = orderRepo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Order", "id", id));
        return toResponse(o);
    }

    public List<OrderResponse> getByStatus(String status) {
        OrderStatus os = OrderStatus.valueOf(status.toUpperCase());
        return orderRepo.findByOrderStatus(os).stream().map(this::toResponse).collect(Collectors.toList());
    }

    @Transactional
    public OrderResponse create(OrderRequest req) {
        Order order = new Order("GUEST", req.getTableNumber());
        for (OrderItemRequest itemReq : req.getItems()) {
            Menu m = menuRepo.findById(itemReq.getMenuItemId()).orElseThrow(() -> new ResourceNotFoundException("Menu", "id", itemReq.getMenuItemId()));
            if (!m.isAvailable()) throw new IllegalArgumentException("Item not available: " + m.getName());
            order.addItem(m);
        }
        order.calculateTotal();
        return toResponse(orderRepo.save(order));
    }

    @Transactional
    public OrderResponse updateStatus(Long id, OrderStatusRequest req) {
        Order o = orderRepo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Order", "id", id));
        o.setOrderStatus(OrderStatus.valueOf(req.getStatus().toUpperCase()));
        return toResponse(orderRepo.save(o));
    }

    private OrderResponse toResponse(Order o) {
        List<OrderItemResponse> items = o.getItems().stream()
                .map(m -> new OrderItemResponse(m.getId(), m.getName(), 1, m.getPrice(), m.getPrice()))
                .collect(Collectors.toList());
        return new OrderResponse(o.getId(), o.getOrderId(), o.getTableNumber(), o.getOrderStatus().name(), o.getTotal(), items);
    }
}
