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
public class PaymentService {
    private final PaymentRepository paymentRepo;
    private final OrderRepository orderRepo;

    public PaymentService(PaymentRepository paymentRepo, OrderRepository orderRepo) {
        this.paymentRepo = paymentRepo; this.orderRepo = orderRepo;
    }

    @Transactional
    public PaymentResponse process(PaymentRequest req) {
        Order order = orderRepo.findById(req.getOrderId()).orElseThrow(() -> new ResourceNotFoundException("Order", "id", req.getOrderId()));
        if (order.getOrderStatus() != OrderStatus.SERVED) throw new IllegalArgumentException("Order must be SERVED");
        if (Math.abs(order.getTotal() - req.getAmount()) > 0.01) throw new IllegalArgumentException("Amount mismatch");

        Payment p;
        String method = req.getMethod().toUpperCase();
        if (method.equals("CASH")) {
            p = new OfflinePayment(req.getAmount(), "CASH");
        } else {
            p = new OnlinePayment(req.getAmount(), method);
        }
        p.process();
        order.setPaymentStatus("PAID");
        order.setOrderStatus(OrderStatus.PAID);
        orderRepo.save(order);
        return toResponse(paymentRepo.save(p));
    }

    public List<PaymentResponse> getAll() {
        return paymentRepo.findAll().stream().map(this::toResponse).collect(Collectors.toList());
    }

    private PaymentResponse toResponse(Payment p) {
        return new PaymentResponse(p.getId(), p.getPaymentId(), p.getAmount(), p.getPaymentType(), p.getStatus());
    }
}
