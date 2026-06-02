package com.rms.model;

import com.rms.enums.PaymentMethod;
import jakarta.persistence.*;

@Entity
@DiscriminatorValue("ONLINE")
public class OnlinePayment extends Payment {

    private String transactionId;
    private String platform;

    public OnlinePayment() { super(); }

    public OnlinePayment(double amount, String platform) {
        super(amount, PaymentMethod.CARD);
        this.platform = platform;
        this.transactionId = "TXN-" + System.currentTimeMillis();
    }

    public String getTransactionId() { return transactionId; }
    public String getPlatform() { return platform; }

    @Override
    public String getPaymentType() { return "ONLINE - " + platform; }

    @Override
    public void process() {
        try {
            System.out.println("[OnlinePayment] Processing $" + String.format("%.2f", amount) + " via " + platform);
            confirmPayment();
        } catch (Exception e) {
            System.out.println("[OnlinePayment] Error: " + e.getMessage());
            this.status = "FAILED";
        }
    }

    public void confirmPayment() {
        try {
            if (amount <= 0) throw new IllegalArgumentException("Invalid amount");
            this.status = "COMPLETED";
            System.out.println("[OnlinePayment] Confirmed. TXN: " + transactionId);
        } catch (Exception e) {
            System.out.println("[OnlinePayment] Confirmation failed: " + e.getMessage());
            this.status = "FAILED";
        }
    }
}
