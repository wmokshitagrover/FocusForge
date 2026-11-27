package edu.focusforge.model;
import edu.focusforge.exception.InvalidDurationException;
import edu.focusforge.exception.StrictModeViolationException;
public class PomodoroCycle extends WorkSession {
 private final int workDuration=25,breakDuration=5;
 public PomodoroCycle()throws InvalidDurationException{super(25);}
 @Override protected void validatePause()throws StrictModeViolationException{if(pauseCount>=2)throw new StrictModeViolationException("Pomodoro allows at most two pauses.");pauseCount++;}
 public int getWorkDuration(){return workDuration;}public int getBreakDuration(){return breakDuration;}
}
