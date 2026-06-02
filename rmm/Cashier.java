import java.io.*;
import java.util.*;

public class Cashier extends Staff {

    private List<Payment> processedPayments;

    public Cashier() {
        super();
        this.processedPayments = new ArrayList<>();
    }

    public Cashier(String username, String password, double salary) {
        super(username, password, "Cashier", salary);
        this.processedPayments = new ArrayList<>();
    }

    public List<Payment> getProcessedPayments() {
        return Collections.unmodifiableList(processedPayments);
    }

    public double generateBills(order order) {
        try {
            if (order == null) {
                throw new IllegalArgumentException("Order cannot be null");
            }
            double total = order.calculateTotal();
            System.out.println("[Cashier] Bill generated for Order #" + order.getOrderId() + " - Total: $" + String.format("%.2f", total));
            return total;
        } catch (Exception e) {
            System.out.println("[Cashier] Error generating bill: " + e.getMessage());
            return 0.0;
        }
    }

    public void issueReceipt(Payment payment) {
        try {
            if (payment == null) {
                throw new IllegalArgumentException("Payment cannot be null");
            }
            processedPayments.add(payment);
            System.out.println("[Cashier] === RECEIPT ===");
            System.out.println("[Cashier] Payment ID: " + payment.getPaymentId());
            System.out.println("[Cashier] Amount: $" + String.format("%.2f", payment.getAmount()));
            System.out.println("[Cashier] Method: " + payment.getPaymentType());
            System.out.println("[Cashier] ===============");
        } catch (Exception e) {
            System.out.println("[Cashier] Error issuing receipt: " + e.getMessage());
        }
    }

    public void processPayment(order order, Payment payment) {
        try {
            double bill = generateBills(order);
            if (Math.abs(payment.getAmount() - bill) > 0.01) {
                throw new IllegalArgumentException("Payment amount $" + payment.getAmount() + " does not match bill $" + bill);
            }
            payment.process();
            issueReceipt(payment);
            order.setPaymentStatus("PAID");
        } catch (Exception e) {
            System.out.println("[Cashier] Error processing payment: " + e.getMessage());
        }
    }

    @Override
    public String toString() {
        return "Cashier{staffID='" + getStaffID() + "', paymentsProcessed=" + processedPayments.size() + "}";
    }
}
