package assignment2;

abstract class ClaimDecision {
    protected String decisionNote;
    public abstract String getDecisionNote();
}

class ApprovedDecision extends ClaimDecision {
    public ApprovedDecision(String note) {
        this.decisionNote = note;
    }
    @Override
    public String getDecisionNote() {
        return "APPROVED: " + decisionNote;
    }
}

class RejectedDecision extends ClaimDecision {
    public RejectedDecision(String note) {
        this.decisionNote = note;
    }
    @Override
    public String getDecisionNote() {
        return "REJECTED: " + decisionNote;
    }
}

