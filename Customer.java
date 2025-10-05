package assignment2;

import java.util.ArrayList;
import java.util.List;

public class Customer {
    private int customerId;
    private String name;
    private String contactInfo;
    private List<Policy> policies;

    public Customer(int customerId, String name, String contactInfo) {
        this.customerId = customerId;
        this.name = name;
        this.contactInfo = contactInfo;
        this.policies = new ArrayList<>();
    }

    public int getCustomerId() { return customerId; }
    public String getName() { return name; }
    public String getContactInfo() { return contactInfo;}

    public void addPolicy(Policy policy) {
        policies.add(policy);
    }

    public List<Policy> getPolicies() {
        return policies;
    }

    @Override
    public String toString() {
        return "Customer [ID=" + customerId + ", Name=" + name + ", Contact=" + contactInfo + "]";
    }
}
