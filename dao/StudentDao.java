package dao;

import models.Student;
import java.util.List;

public interface StudentDao {
    List<Student> findAll();
    void save(Student s);
    void delete(int id);
}
