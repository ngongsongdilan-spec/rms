package com.rms.service;

import com.rms.dto.*;
import com.rms.enums.OrderStatus;
import com.rms.enums.OrderType;
import com.rms.exception.ResourceNotFoundException;
import com.rms.model.*;
import com.rms.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class OrderService {
    private final OrderRepository orderRepo;
    private final MenuRepository menuRepo;
    private final CustomerRepository customerRepo;

    public OrderService(OrderRepository orderRepo, MenuRepository menuRepo, CustomerRepository customerRepo) {
        this.orderRepo = orderRepo; this.menuRepo = menuRepo; this.customerRepo = customerRepo;
    }

    @Transactional(readOnly = true)
    public List<OrderResponse> getAll() {
        return orderRepo.findAll().stream().map(this::toResponse).collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public OrderResponse getById(Long id) {
        Order o = orderRepo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Order", "id", id));
        return toResponse(o);
    }

    @Transactional(readOnly = true)
    public List<OrderResponse> getByStatus(String status) {
        OrderStatus os = OrderStatus.valueOf(status.toUpperCase());
        return orderRepo.findByOrderStatus(os).stream().map(this::toResponse).collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<OrderResponse> getByCustomerEmail(String email) {
        return orderRepo.findByCustomerEmail(email).stream().map(this::toResponse).collect(Collectors.toList());
    }

    @Transactional
    public OrderResponse create(OrderRequest req, String customerEmail) {
        int tableNum = req.getTableNumber() != null ? req.getTableNumber() : 0;
        Order order = new Order(customerEmail != null ? customerEmail : "GUEST", tableNum);

        if (req.getOrderType() != null) {
            order.setOrderType(OrderType.valueOf(req.getOrderType().toUpperCase()));
        }

        Customer customer = customerEmail != null ? customerRepo.findByUsername(customerEmail).orElse(null) : null;
        if (customer != null) {
            order.setCustomer(customer);
        }

        for (OrderItemRequest itemReq : req.getItems()) {
            Menu m = menuRepo.findById(itemReq.getMenuItemId())
                .orElseThrow(() -> new ResourceNotFoundException("Menu", "id", itemReq.getMenuItemId()));
            if (!m.isAvailable()) throw new IllegalArgumentException("Item not available: " + m.getName());
            order.addItem(m, itemReq.getQuantity());
        }
        order.calculateTotal();
        order.setCreatedAt(java.time.LocalDateTime.now().toString());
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
                .map(oi -> new OrderItemResponse(oi.getId(), oi.getMenu().getName(),
                    oi.getQuantity(), oi.getMenu().getPrice(), oi.getSubtotal()))
                .collect(Collectors.toList());

        String customerEmail = null;
        String customerName = null;
        if (o.getCustomer() != null) {
            customerEmail = o.getCustomer().getUsername();
            customerName = o.getCustomer().getName();
        }

        return new OrderResponse(o.getId(), o.getOrderId(), o.getTableNumber(),
            o.getOrderStatus().name(), o.getTotal(), items,
            o.getOrderType() != null ? o.getOrderType().name() : "DINE_IN",
            customerEmail, customerName,
            o.getPaymentStatus(), o.getCreatedAt());
    }
}
