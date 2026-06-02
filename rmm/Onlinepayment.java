import java.io.*;
import java.util.*;

public class Onlinepayment extends Payment {

    private String transactionId;
    private String platform;

    public Onlinepayment() {
        super();
        this.platform = "UNKNOWN";
    }

    public Onlinepayment(double amount, String platform) {
        super(amount);
        this.platform = platform;
        this.transactionId = "TXN-" + System.currentTimeMillis();
    }

    public String getTransactionId() {
        return transactionId;
    }

    public String getPlatform() {
        return platform;
    }

    @Override
    public String getPaymentType() {
        return "ONLINE - " + platform;
    }

    @Override
    public void process() {
        try {
            System.out.println("[OnlinePayment] Processing $" + String.format("%.2f", amount) + " via " + platform);
            confirmPayment();
        } catch (Exception e) {
            System.out.println("[OnlinePayment] Error processing payment: " + e.getMessage());
            this.status = "FAILED";
        }
    }

    public void confirmPayment() {
        try {
            if (amount <= 0) {
                throw new IllegalArgumentException("Invalid amount");
            }
            this.status = "COMPLETED";
            System.out.println("[OnlinePayment] Payment #" + paymentId + " confirmed. Transaction: " + transactionId);
        } catch (Exception e) {
            System.out.println("[OnlinePayment] Confirmation failed: " + e.getMessage());
            this.status = "FAILED";
        }
    }

    @Override
    public String toString() {
        return "OnlinePayment{id=" + paymentId + ", amount=$" + String.format("%.2f", amount) + ", platform='" + platform + "'}";
    }
}
