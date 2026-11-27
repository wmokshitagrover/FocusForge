package edu.focusforge.policy;

import java.util.*;

public class StrictKillPolicy extends DistractionPolicy {
    private final Set<String> blacklist = new HashSet<>();
    private final boolean allowTermination;
    public StrictKillPolicy() { this(false); }
    public StrictKillPolicy(boolean allowTermination) {
        this.allowTermination = allowTermination;
        blacklist.addAll(List.of("game", "steam", "discord"));
    }
    public void addToBlacklist(String processName) {
        if (processName != null && !processName.isBlank()) blacklist.add(processName.toLowerCase(Locale.ROOT));
    }
    @Override public String handleDistraction(String appName) {
        if (appName == null) return "No application name supplied.";
        boolean match = blacklist.stream().anyMatch(appName.toLowerCase(Locale.ROOT)::contains);
        if (!match) return appName + " is not on the distraction list.";
        if (!allowTermination)
            return "Blocked app detected: " + appName + ". Termination is disabled in safe demo mode.";
        // Explicit opt-in only. Process names are checked; no shell command is executed.
        int count = 0;
        for (ProcessHandle process : ProcessHandle.allProcesses().toList()) {
            String command = process.info().command().orElse("").toLowerCase(Locale.ROOT);
            if (command.contains(appName.toLowerCase(Locale.ROOT)) && process.pid() != ProcessHandle.current().pid()) {
                if (process.destroy()) count++;
            }
        }
        return "Termination requests sent: " + count;
    }
    @Override public String getPolicyName() { return "Strict Kill"; }
}
