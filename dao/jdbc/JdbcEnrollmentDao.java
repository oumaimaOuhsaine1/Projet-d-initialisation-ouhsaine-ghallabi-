package dao.jdbc;

import dao.EnrollmentDao;
import models.Course;
import DB.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class JdbcEnrollmentDao implements EnrollmentDao {

    @Override
    public void enroll(int studentId, int courseId) {
        String sql = "INSERT INTO enrollment(student_id, course_id) VALUES(?,?)";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, studentId);
            ps.setInt(2, courseId);
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    @Override
    public List<Course> findCoursesByStudent(int studentId) {
        List<Course> list = new ArrayList<>();
        String sql = "SELECT c.id, c.title FROM course c JOIN enrollment e ON c.id = e.course_id WHERE e.student_id = ?";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, studentId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(new Course(rs.getInt(1), rs.getString(2)));
                }
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }
}
