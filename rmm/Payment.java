import java.io.*;
import java.util.*;

public abstract class Payment {

    protected int paymentId;
    protected double amount;
    protected String status;
    private static int idCounter = 1;

    public Payment() {
        this.paymentId = idCounter++;
        this.status = "PENDING";
    }

    public Payment(double amount) {
        this();
        if (amount <= 0) {
            throw new IllegalArgumentException("Payment amount must be positive");
        }
        this.amount = amount;
    }

    public int getPaymentId() {
        return paymentId;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Payment amount must be positive");
        }
        this.amount = amount;
    }

    public String getStatus() {
        return status;
    }

    public abstract String getPaymentType();

    public abstract void process();

    public void createPayment(double amount) {
        try {
            if (amount <= 0) {
                throw new IllegalArgumentException("Amount must be positive");
            }
            this.amount = amount;
            this.status = "PENDING";
            System.out.println("[Payment] Payment #" + paymentId + " created for $" + String.format("%.2f", amount));
        } catch (Exception e) {
            System.out.println("[Payment] Error creating payment: " + e.getMessage());
        }
    }

    @Override
    public String toString() {
        return "Payment{id=" + paymentId + ", amount=$" + String.format("%.2f", amount) + ", status='" + status + "'}";
    }
}
