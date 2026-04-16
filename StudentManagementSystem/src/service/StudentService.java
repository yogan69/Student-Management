package service;

import java.util.List;
import dao.StudentDAO;
import model.Student;

public class StudentService {

    StudentDAO dao = new StudentDAO();

    public void addStudent(String id, String name, int age, String course, String email) {
        dao.addStudent(new Student(id, name, age, course, email));
    }

    public void viewStudents() {
        List<Student> list = dao.getAllStudents();

        for (Student s : list) {
            System.out.println(s.getsId() + " | " + s.getName() + " | " +
                    s.getAge() + " | " + s.getCourse() + " | " + s.getEmail());
        }
    }

    public void searchStudent(String id) {
        Student s = dao.getStudentById(id);

        if (s != null) {
            System.out.println("Found: " + s.getName() + ", " + s.getEmail());
        } else {
            System.out.println("Not Found");
        }
    }

    public void updateStudent(String id, String name, int age, String course, String email) {
        dao.updateStudent(id, name, age, course, email);
    }

    public void deleteStudent(String id) {
        dao.deleteStudent(id);
    }
}