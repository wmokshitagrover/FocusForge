package edu.focusforge.model;

import edu.focusforge.exception.InvalidDurationException;
import edu.focusforge.exception.StrictModeViolationException;

public class DeepFocusBlock extends WorkSession {
    private final int breakDuration = 10;
    public DeepFocusBlock() throws InvalidDurationException { super(50); }
    @Override protected void validatePause() throws StrictModeViolationException {
        throw new StrictModeViolationException("Pausing is locked during Deep Focus.");
    }
    public int getBreakDuration() { return breakDuration; }
}
