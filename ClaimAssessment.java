package assignment2;

class ClaimAssessment {
    private String remarks;
    private boolean eligible;

    public ClaimAssessment(String remarks, boolean eligible) {
        this.remarks = remarks;
        this.eligible = eligible;
    }

    public boolean isEligible() { return eligible; }
    public String getRemarks() { return remarks; }
}
