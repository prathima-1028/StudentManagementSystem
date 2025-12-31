package Menu;

import DAO.StudentDAO;
import model.Student;
import java.util.ArrayList;
import java.util.Scanner;

public class StudentApp {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StudentDAO dao = new StudentDAO();

        while (true) {
            System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Update Student Age");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    System.out.print("Enter ID: ");
                    int id = Integer.parseInt(sc.nextLine());

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Age: ");
                    int age = Integer.parseInt(sc.nextLine());

                    System.out.print("Enter Email: ");
                    String email = sc.nextLine();

                    Student s = new Student(id, name, age, email);
                    dao.addStudent(s);
                    break;

                case 2:
                    ArrayList<Student> list = dao.getAllStudents();
                    System.out.println("\nID  Name  Age  Email");
                    for (Student st : list) {
                        System.out.println(
                                st.getStudentId() + " " +
                                        st.getName() + " " +
                                        st.getAge() + " " +
                                        st.getEmail()
                        );
                    }
                    break;

                case 3:
                    System.out.print("Enter Student ID: ");
                    int uid = Integer.parseInt(sc.nextLine());

                    System.out.print("Enter New Age: ");
                    int newAge = Integer.parseInt(sc.nextLine());

                    dao.updateStudentAge(uid, newAge);
                    break;

                case 4:
                    System.out.print("Enter Student ID to delete: ");
                    int did = Integer.parseInt(sc.nextLine());

                    dao.deleteStudent(did);
                    break;

                case 5:
                    System.out.println("Exiting... Thank you!");
                    sc.close();
                    System.exit(0);

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
