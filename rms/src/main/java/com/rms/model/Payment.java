package com.rms.model;

import com.rms.enums.PaymentMethod;
import jakarta.persistence.*;

@Entity
@Table(name = "payments")
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "payment_type", discriminatorType = DiscriminatorType.STRING)
public abstract class Payment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String paymentIdStr = "PAY-" + System.currentTimeMillis();

    protected double amount;
    protected String status = "PENDING";

    @Enumerated(EnumType.STRING)
    protected PaymentMethod paymentMethod;

    public Payment() {}

    public Payment(double amount, PaymentMethod method) {
        if (amount <= 0) throw new IllegalArgumentException("Amount must be positive");
        this.amount = amount;
        this.paymentMethod = method;
    }

    public Long getId() { return id; }
    public String getPaymentId() { return paymentIdStr; }
    public double getAmount() { return amount; }
    public void setAmount(double amount) { if (amount <= 0) throw new IllegalArgumentException("Amount must be positive"); this.amount = amount; }
    public String getStatus() { return status; }
    public PaymentMethod getPaymentMethod() { return paymentMethod; }

    public abstract String getPaymentType();
    public abstract void process();

    public void createPayment(double amount) {
        try {
            if (amount <= 0) throw new IllegalArgumentException("Amount must be positive");
            this.amount = amount; this.status = "PENDING";
        } catch (Exception e) { System.out.println("[Payment] Error: " + e.getMessage()); }
    }

    @Override
    public String toString() {
        return "Payment{id=" + paymentIdStr + ", amount=$" + String.format("%.2f", amount) + ", status='" + status + "'}";
    }
}
