package com.rms.model;

import com.rms.enums.PaymentMethod;
import jakarta.persistence.*;

@Entity
@DiscriminatorValue("OFFLINE")
public class OfflinePayment extends Payment {

    private String paymentMethodStr = "CASH";

    public OfflinePayment() { super(); }

    public OfflinePayment(double amount, String method) {
        super(amount, PaymentMethod.CASH);
        this.paymentMethodStr = method.toUpperCase();
    }

    public String getPaymentMethodStr() { return paymentMethodStr; }

    @Override
    public String getPaymentType() { return "OFFLINE - " + paymentMethodStr; }

    @Override
    public void process() {
        try {
            System.out.println("[OfflinePayment] Processing $" + String.format("%.2f", amount) + " via " + paymentMethodStr);
            this.status = "COMPLETED";
        } catch (Exception e) {
            System.out.println("[OfflinePayment] Error: " + e.getMessage());
            this.status = "FAILED";
        }
    }
}
