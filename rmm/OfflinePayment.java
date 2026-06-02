import java.io.*;
import java.util.*;

public class OfflinePayment extends Payment {

    private String paymentMethod;

    public OfflinePayment() {
        super();
        this.paymentMethod = "CASH";
    }

    public OfflinePayment(double amount, String method) {
        super(amount);
        this.paymentMethod = method.toUpperCase();
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    @Override
    public String getPaymentType() {
        return "OFFLINE - " + paymentMethod;
    }

    @Override
    public void process() {
        try {
            System.out.println("[OfflinePayment] Processing $" + String.format("%.2f", amount) + " via " + paymentMethod);
            this.status = "COMPLETED";
            System.out.println("[OfflinePayment] Payment #" + paymentId + " completed");
        } catch (Exception e) {
            System.out.println("[OfflinePayment] Error processing payment: " + e.getMessage());
            this.status = "FAILED";
        }
    }

    @Override
    public String toString() {
        return "OfflinePayment{id=" + paymentId + ", amount=$" + String.format("%.2f", amount) + ", method='" + paymentMethod + "'}";
    }
}
