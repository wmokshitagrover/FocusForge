package edu.focusforge.model;

import edu.focusforge.exception.InvalidDurationException;
import edu.focusforge.exception.SessionAlreadyActiveException;
import edu.focusforge.interfaces.Trackable;
import edu.focusforge.interfaces.Rewardable;

public abstract class WorkSession implements Trackable, Rewardable {
    protected int sessionId;
    protected int durationMinutes;
    protected int remainingSeconds;
    protected boolean active;
    protected boolean paused;
    protected int pauseCount;
    protected long startedAtMillis;
    protected int elapsedSeconds;

    protected WorkSession(int durationMinutes) throws InvalidDurationException {
        if (durationMinutes <= 0 || durationMinutes > 600)
            throw new InvalidDurationException("Duration must be between 1 and 600 minutes.");
        this.durationMinutes = durationMinutes;
        this.remainingSeconds = durationMinutes * 60;
    }

    public void start() throws SessionAlreadyActiveException {
        if (active) throw new SessionAlreadyActiveException("A session is already active.");
        active = true; paused = false; startedAtMillis = System.currentTimeMillis();
    }
    public void pause() throws Exception {
        if (!active) throw new IllegalStateException("No active session.");
        if (paused) return;
        validatePause();
        paused = true;
    }
    public void resume() {
        if (active && paused) paused = false;
    }
    public void stop() { active = false; paused = false; }
    protected void validatePause() throws Exception { }
    public void tick() {
        if (active && !paused && remainingSeconds > 0) {
            remainingSeconds--; elapsedSeconds++;
            if (remainingSeconds == 0) onTimerComplete();
        }
    }
    protected void onTimerComplete() { stop(); }
    public int getRemainingSeconds() { return remainingSeconds; }
    public int getDurationMinutes() { return durationMinutes; }
    public boolean isActive() { return active; }
    public boolean isPaused() { return paused; }
    public int getPauseCount() { return pauseCount; }
    public int getElapsedSeconds() { return elapsedSeconds; }
    public void setSessionId(int id) { sessionId = id; }
    public int getSessionId() { return sessionId; }
    public String getSessionType() { return getClass().getSimpleName(); }
    @Override public String getTimerState() {
        return !active ? "STOPPED" : paused ? "PAUSED" : "RUNNING";
    }
    @Override public double getFocusEfficiency() {
        if (durationMinutes == 0) return 0;
        return Math.min(100.0, (elapsedSeconds / (durationMinutes * 60.0)) * 100.0);
    }
    @Override public int calculateXP() { return Math.max(0, elapsedSeconds / 60); }
    @Override public int calculateCoins() { return Math.max(0, elapsedSeconds / 300); }
}
