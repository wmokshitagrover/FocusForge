package edu.focusforge.model;

import edu.focusforge.exception.InvalidDurationException;
import java.util.Objects;

public class StudySprint extends WorkSession {
    private final String courseTag;
    private final String targetGoal;
    public StudySprint(int minutes, String courseTag, String targetGoal) throws InvalidDurationException {
        super(minutes);
        this.courseTag = Objects.requireNonNullElse(courseTag, "General");
        this.targetGoal = Objects.requireNonNullElse(targetGoal, "Complete study sprint");
    }
    public String getCourseTag() { return courseTag; }
    public String getTargetGoal() { return targetGoal; }
}
