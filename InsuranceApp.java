package assignment2;
import java.util.*;

public class InsuranceApp {
    private static Scanner sc = new Scanner(System.in);
    private static Map<Integer, Customer> customers = new HashMap<>();
    private static Map<Integer, Policy> policies = new HashMap<>();
    private static Map<Integer, Claim> claims = new HashMap<>();
    private static int customerCounter = 1, policyCounter = 1, paymentCounter = 1, claimCounter = 1, payoutCounter = 1;

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n=== Insurance Management System ===");
            System.out.println("1. Add Customer");
            System.out.println("2. Create Policy");
            System.out.println("3. Record Premium");
            System.out.println("4. File Claim");
            System.out.println("5. Assess Claim");
            System.out.println("6. Decide Claim");
            System.out.println("7. Process Payout");
            System.out.println("8. Exit");
            System.out.print("Choose option: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> addCustomer();
                case 2 -> createPolicy();
                case 3 -> recordPremium();
                case 4 -> fileClaim();
                case 5 -> assessClaim();
                case 6 -> decideClaim();
                case 7 -> processPayout();
                case 8 -> { System.out.println("Exiting..."); return; }
                default -> System.out.println("Invalid choice!");
            }
        }
    }

    private static void addCustomer() {
        System.out.print("Enter customer name: ");
        String name = sc.nextLine();
        System.out.print("Enter contact info: ");
        String contact = sc.nextLine();
        Customer c = new Customer(customerCounter++, name, contact);
        customers.put(c.getCustomerId(), c);
        System.out.println("Customer added: " + c);
    }

    private static void createPolicy() {
        System.out.print("Enter customer ID: ");
        int cid = sc.nextInt();
        sc.nextLine();
        Customer c = customers.get(cid);
        if (c == null) { System.out.println("Customer not found!"); return; }

        System.out.print("Enter policy type: ");
        String type = sc.nextLine();
        Policy p = new Policy(policyCounter++, type, "Active", c);
        policies.put(p.getPolicyId(), p);
        c.addPolicy(p);
        System.out.println("Policy created: " + p);
    }

    private static void recordPremium() {
        System.out.print("Enter policy ID: ");
        int pid = sc.nextInt();
        Policy p = policies.get(pid);
        if (p == null) { System.out.println("Policy not found!"); return; }

        System.out.print("Enter premium amount: ");
        double amt = sc.nextDouble();
        PremiumPayment pay = new PremiumPayment(paymentCounter++, amt);
        p.addPayment(pay);
        System.out.println("Premium recorded: " + pay);
    }

    private static void fileClaim() {
        System.out.print("Enter policy ID: ");
        int pid = sc.nextInt();
        Policy p = policies.get(pid);
        if (p == null || !"Active".equals(p.getStatus())) {
            System.out.println("Invalid or inactive policy!");
            return;
        }
        Claim cl = new Claim(claimCounter++, p);
        claims.put(cl.getClaimId(), cl);
        System.out.println("Claim filed: " + cl);
    }

    private static void assessClaim() {
        System.out.print("Enter claim ID: ");
        int cid = sc.nextInt();
        Claim cl = claims.get(cid);
        if (cl == null) { System.out.println("Claim not found!"); return; }

        System.out.print("Is claim eligible? (true/false): ");
        boolean eligible = sc.nextBoolean();
        sc.nextLine();
        System.out.print("Remarks: ");
        String remarks = sc.nextLine();

        ClaimAssessment assessment = new ClaimAssessment(remarks, eligible);
        cl.setStatus("Assessed");
        System.out.println("Claim Assessed: " + assessment.getRemarks());
    }

    private static void decideClaim() {
        System.out.print("Enter claim ID: ");
        int cid = sc.nextInt();
        Claim cl = claims.get(cid);
        if (cl == null) { System.out.println("Claim not found!"); return; }

        System.out.print("Approve claim? (yes/no): ");
        String dec = sc.next();
        if (dec.equalsIgnoreCase("yes")) {
            cl.setDecision(new ApprovedDecision("Valid claim"));
            cl.setStatus("Approved");
        } else {
            cl.setDecision(new RejectedDecision("Not eligible"));
            cl.setStatus("Rejected");
        }
        System.out.println("Decision: " + cl.getDecision().getDecisionNote());
    }

    private static void processPayout() {
        System.out.print("Enter claim ID: ");
        int cid = sc.nextInt();
        Claim cl = claims.get(cid);
        if (cl == null || !"Approved".equals(cl.getStatus())) {
            System.out.println("Claim not approved or not found!");
            return;
        }
        double amt = 10000; 
        Payout p = new Payout(payoutCounter++, cl, amt);
        System.out.println("Payout processed: " + p);
    }
}



