package assignment2;

import java.util.Date;

public class PremiumPayment {
    private int paymentId;
    private double amount;
    private Date date;

    public PremiumPayment(int paymentId, double amount) {
        this.paymentId = paymentId;
        this.amount = amount;
        this.date = new Date(); 
    }

    public int getPaymentId() { return paymentId; }
    public double getAmount() { return amount; }
    public Date getDate() { return date; }

    @Override
    public String toString() {
        return "PremiumPayment [ID=" + paymentId + ", Amount=" + amount + ", Date=" + date + "]";
    }
}
