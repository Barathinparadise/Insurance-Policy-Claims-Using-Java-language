package assignment2;

import java.util.ArrayList;
import java.util.List;

public class Policy {
    private int policyId;
    private String type;
    private String status; 
    private Customer customer;
    private List<PremiumPayment> payments;

    public Policy(int policyId, String type, String status, Customer customer) {
        this.policyId = policyId;
        this.type = type;
        this.status = status;
        this.customer = customer;
        this.payments = new ArrayList<>();
    }

    public int getPolicyId() { return policyId; }
    public String getType() { return type; }
    public String getStatus() { return status; }
    public Customer getCustomer() { return customer; }
    public List<PremiumPayment> getPayments() { return payments; }

    public void setStatus(String status) { this.status = status; }

    public void addPayment(PremiumPayment payment) {
        payments.add(payment);
    }

    @Override
    public String toString() {
        return "Policy [ID=" + policyId + ", Type=" + type + ", Status=" + status + "]";
    }
}
