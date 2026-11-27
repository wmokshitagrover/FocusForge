package edu.focusforge.model;

import edu.focusforge.interfaces.Schedulable;
import java.time.LocalDate;

public class Task implements Schedulable {
    private int taskId, courseId, estimatedMinutes;
    private String title;
    private LocalDate deadline;
    private boolean completed;
    public Task(int taskId, int courseId, String title, LocalDate deadline, int estimatedMinutes) {
        this.taskId=taskId; this.courseId=courseId; this.title=title;
        this.deadline=deadline; this.estimatedMinutes=Math.max(1,estimatedMinutes);
    }
    public int getTaskId(){return taskId;} public int getCourseId(){return courseId;}
    public String getTitle(){return title;} public LocalDate getDeadline(){return deadline;}
    public boolean isCompleted(){return completed;} public void markComplete(){completed=true;}
    @Override public void setDeadline(LocalDate deadline){this.deadline=deadline;}
    @Override public int estimateDuration(){return estimatedMinutes;}
}
