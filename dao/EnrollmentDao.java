package dao;

import models.Course;
import java.util.List;

public interface EnrollmentDao {
    void enroll(int studentId, int courseId);
    java.util.List<Course> findCoursesByStudent(int studentId);
}
