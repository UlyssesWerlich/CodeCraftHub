package com.codecrafthub.dto;

/**
 * Data Transfer Object for course statistics.
 * Contains aggregated information about courses in the system.
 */
public class CourseStats {
    private long totalCourses;
    private long notStartedCount;
    private long inProgressCount;
    private long completedCount;

    public CourseStats() {
    }

    public CourseStats(long totalCourses, long notStartedCount, long inProgressCount, long completedCount) {
        this.totalCourses = totalCourses;
        this.notStartedCount = notStartedCount;
        this.inProgressCount = inProgressCount;
        this.completedCount = completedCount;
    }

    public long getTotalCourses() {
        return totalCourses;
    }

    public void setTotalCourses(long totalCourses) {
        this.totalCourses = totalCourses;
    }

    public long getNotStartedCount() {
        return notStartedCount;
    }

    public void setNotStartedCount(long notStartedCount) {
        this.notStartedCount = notStartedCount;
    }

    public long getInProgressCount() {
        return inProgressCount;
    }

    public void setInProgressCount(long inProgressCount) {
        this.inProgressCount = inProgressCount;
    }

    public long getCompletedCount() {
        return completedCount;
    }

    public void setCompletedCount(long completedCount) {
        this.completedCount = completedCount;
    }
}
