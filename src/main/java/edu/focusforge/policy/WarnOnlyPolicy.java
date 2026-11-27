package edu.focusforge.policy;

public class WarnOnlyPolicy extends DistractionPolicy {
    @Override public String handleDistraction(String appName) {
        return "Warning: " + appName + " may distract you. Return to your task.";
    }
    @Override public String getPolicyName() { return "Warn Only"; }
}
