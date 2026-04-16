package dao;

import java.sql.*;
import java.util.*;
import model.Student;
import util.DBConnection;

public class StudentDAO {

    // ➕ Add Student
    public void addStudent(Student s) {
        try {
            Connection con = DBConnection.getConnection();

            String query = "INSERT INTO students VALUES(?,?,?,?,?)";
            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, s.getsId());
            ps.setString(2, s.getName());
            ps.setInt(3, s.getAge());
            ps.setString(4, s.getCourse());
            ps.setString(5, s.getEmail());

            ps.executeUpdate();
            System.out.println("✅ Student Added");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // 📄 View All Students
    public List<Student> getAllStudents() {
        List<Student> list = new ArrayList<>();

        try {
            Connection con = DBConnection.getConnection();
            String query = "SELECT * FROM students";
            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(query);

            while (rs.next()) {
                Student s = new Student(
                        rs.getString("s_id"),
                        rs.getString("name"),
                        rs.getInt("age"),
                        rs.getString("course"),
                        rs.getString("email")
                );
                list.add(s);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    // 🔍 Get Student by s_id
    public Student getStudentById(String s_id) {
        Student s = null;

        try {
            Connection con = DBConnection.getConnection();

            String query = "SELECT * FROM students WHERE s_id=?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, s_id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                s = new Student(
                        rs.getString("s_id"),
                        rs.getString("name"),
                        rs.getInt("age"),
                        rs.getString("course"),
                        rs.getString("email")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return s;
    }

    // ✏️ Update using s_id
    public void updateStudent(String s_id, String name, int age, String course, String email) {
        try {
            Connection con = DBConnection.getConnection();

            String query = "UPDATE students SET name=?, age=?, course=?, email=? WHERE s_id=?";
            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, name);
            ps.setInt(2, age);
            ps.setString(3, course);
            ps.setString(4, email);
            ps.setString(5, s_id);

            int rows = ps.executeUpdate();

            if (rows > 0)
                System.out.println("✅ Updated");
            else
                System.out.println("❌ Student Not Found");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ❌ Delete using s_id
    public void deleteStudent(String s_id) {
        try {
            Connection con = DBConnection.getConnection();

            String query = "DELETE FROM students WHERE s_id=?";
            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, s_id);

            int rows = ps.executeUpdate();

            if (rows > 0)
                System.out.println("✅ Deleted");
            else
                System.out.println("❌ Student Not Found");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}