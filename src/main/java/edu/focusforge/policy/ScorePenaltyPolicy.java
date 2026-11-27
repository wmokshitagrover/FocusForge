package edu.focusforge.policy;

public class ScorePenaltyPolicy extends DistractionPolicy {
    private final int penalty;
    public ScorePenaltyPolicy() { this(5); }
    public ScorePenaltyPolicy(int penalty) { this.penalty = Math.max(0, penalty); }
    @Override public String handleDistraction(String appName) {
        return "Distraction detected: " + appName + ". Focus score penalty: " + penalty;
    }
    public int getPenalty() { return penalty; }
    @Override public String getPolicyName() { return "Score Penalty"; }
}
