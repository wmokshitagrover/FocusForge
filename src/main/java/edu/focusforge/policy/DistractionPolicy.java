package edu.focusforge.policy;

public abstract class DistractionPolicy {
    public abstract String handleDistraction(String appName);
    public abstract String getPolicyName();
}
