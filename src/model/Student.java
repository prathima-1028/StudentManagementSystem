package model;

public class Student {
    private int studentId;
    private String name;
    private int age;
    private String email;

    public Student(int studentId, String name, int age, String email) {
        this.studentId = studentId;
        this.name = name;
        this.age = age;
        this.email = email;
    }

    public int getStudentId() {
        return studentId;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getEmail() {
        return email;
    }
}
