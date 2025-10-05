package assignment2;

import java.util.Date;

class Payout {
    private int payoutId;
    private Claim claim;
    private double amount;
    private Date date;

    public Payout(int payoutId, Claim claim, double amount) {
        this.payoutId = payoutId;
        this.claim = claim;
        this.amount = amount;
        this.date = new Date();
        claim.setStatus("Paid");
    }

    @Override
    public String toString() {
        return "Payout [ID=" + payoutId + ", ClaimID=" + claim.getClaimId() + ", Amount=" + amount + ", Date=" + date + "]";
    }
}
