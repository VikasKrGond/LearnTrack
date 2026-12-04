package com.airtribe.learntrack.entity;

import com.airtribe.learntrack.enums.CourseStatus;

public class Course {
    private int id;
    private String courseName;
    private String description;
    private int durationInWeeks;
    private boolean active;
    private CourseStatus status;

    public Course() {
        this.active = true;
        this.status = CourseStatus.ACTIVE;
    }

    public Course(int id, String courseName, String description, int durationInWeeks) {
        this.id = id;
        this.courseName = courseName;
        this.description = description;
        this.durationInWeeks = durationInWeeks;
        this.active = true;
        this.status = CourseStatus.ACTIVE;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getCourseName() { return courseName; }
    public void setCourseName(String courseName) { this.courseName = courseName; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public int getDurationInWeeks() { return durationInWeeks; }
    public void setDurationInWeeks(int durationInWeeks) { this.durationInWeeks = durationInWeeks; }

    public boolean isActive() { return active; }
    public void setActive(boolean active) {
        this.active = active;
        this.status = active ? CourseStatus.ACTIVE : CourseStatus.INACTIVE;
    }

    public CourseStatus getStatus() { return status; }
    public void setStatus(CourseStatus status) {
        this.status = status;
        this.active = (status == CourseStatus.ACTIVE);
    }

    @Override
    public String toString() {
        return String.format("ID: %d | %s (%d weeks) | Status: %s | %s",
                id, courseName, durationInWeeks, status, description);
    }
}