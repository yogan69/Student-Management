package model;

public class Student {

    private String s_id;
    private String name;
    private int age;
    private String course;
    private String email;

    public Student(String s_id, String name, int age, String course, String email) {
        this.s_id = s_id;
        this.name = name;
        this.age = age;
        this.course = course;
        this.email = email;
    }

    public String getsId() { return s_id; }
    public String getName() { return name; }
    public int getAge() { return age; }
    public String getCourse() { return course; }
    public String getEmail() { return email; }
}