package DAO;

import java.sql.*;
import java.util.ArrayList;
import model.Student;
import util.DBConnection;

public class StudentDAO {

    // INSERT
    public void addStudent(Student s) {
        String sql = "INSERT INTO students VALUES (?,?,?,?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, s.getStudentId());
            ps.setString(2, s.getName());
            ps.setInt(3, s.getAge());
            ps.setString(4, s.getEmail());

            ps.executeUpdate();
            System.out.println("Student added successfully.");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // SELECT
    public ArrayList<Student> getAllStudents() {
        ArrayList<Student> list = new ArrayList<>();
        String sql = "SELECT * FROM students";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Student s = new Student(
                        rs.getInt("StudentID"),
                        rs.getString("Name"),
                        rs.getInt("Age"),
                        rs.getString("Email")
                );
                list.add(s);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    // UPDATE
    public void updateStudentAge(int id, int age) {
        String sql = "UPDATE students SET Age=? WHERE StudentID=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, age);
            ps.setInt(2, id);

            int rows = ps.executeUpdate();
            System.out.println(rows + " record(s) updated.");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // DELETE
    public void deleteStudent(int id) {
        String sql = "DELETE FROM students WHERE StudentID=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            int rows = ps.executeUpdate();
            System.out.println(rows + " record(s) deleted.");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
