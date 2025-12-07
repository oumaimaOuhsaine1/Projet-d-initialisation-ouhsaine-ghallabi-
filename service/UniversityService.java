package service;

import dao.CourseDao;
import dao.EnrollmentDao;
import dao.StudentDao;
import dao.jdbc.JdbcCourseDao;
import dao.jdbc.JdbcEnrollmentDao;
import dao.jdbc.JdbcStudentDao;
import models.Course;
import models.Student;

import java.util.List;

public class UniversityService {
    private final StudentDao studentDao = new JdbcStudentDao();
    private final CourseDao courseDao = new JdbcCourseDao();
    private final EnrollmentDao enrollmentDao = new JdbcEnrollmentDao();

    public List<Student> listStudents() { return studentDao.findAll(); }
    public void addStudent(String name, String email) { studentDao.save(new Student(name, email)); }
    public void deleteStudent(int id) { studentDao.delete(id); }

    public List<Course> listCourses() { return courseDao.findAll(); }
    public void addCourse(String title) { courseDao.save(new Course(title)); }

    public void enroll(int studentId, int courseId) { enrollmentDao.enroll(studentId, courseId); }
    public List<Course> getCoursesForStudent(int studentId) { return enrollmentDao.findCoursesByStudent(studentId); }
}
