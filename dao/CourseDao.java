package dao;

import models.Course;
import java.util.List;

public interface CourseDao {
    List<Course> findAll();
    void save(Course c);
}
