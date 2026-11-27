package edu.focusforge.model;

public class Course {
    private int courseId, userId;
    private String courseName;
    public Course(int courseId, int userId, String courseName) {
        this.courseId=courseId; this.userId=userId; this.courseName=courseName;
    }
    public int getCourseId(){return courseId;} public int getUserId(){return userId;}
    public String getCourseName(){return courseName;}
}
