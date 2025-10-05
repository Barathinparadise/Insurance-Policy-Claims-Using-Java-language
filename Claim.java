package assignment2;

class Claim {
    private int claimId;
    private Policy policy;
    private String status; 
    private ClaimDecision decision;

    public Claim(int claimId, Policy policy) {
        this.claimId = claimId;
        this.policy = policy;
        this.status = "Filed";
    }

    public int getClaimId() { return claimId; }
    public Policy getPolicy() { return policy; }
    public String getStatus() { return status; }
    public ClaimDecision getDecision() { return decision; }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setDecision(ClaimDecision decision) {
        this.decision = decision;
    }

    @Override
    public String toString() {
        return "Claim [ID=" + claimId + ", PolicyID=" + policy.getPolicyId() + ", Status=" + status + "]";
    }
}
