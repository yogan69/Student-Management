package main;

import java.util.Scanner;
import service.StudentService;

public class MainApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        StudentService service = new StudentService();

        int choice;

        do {
            System.out.println("\n===== Student Management =====");
            System.out.println("1. Add");
            System.out.println("2. View");
            System.out.println("3. Search");
            System.out.println("4. Update");
            System.out.println("5. Delete");
            System.out.println("6. Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("ID: ");
                    String id = sc.nextLine();

                    System.out.print("Name: ");
                    String name = sc.nextLine();

                    System.out.print("Age: ");
                    int age = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Course: ");
                    String course = sc.nextLine();

                    System.out.print("Email: ");
                    String email = sc.nextLine();

                    service.addStudent(id, name, age, course, email);
                    break;

                case 2:
                    service.viewStudents();
                    break;

                case 3:
                    System.out.print("Enter ID: ");
                    service.searchStudent(sc.nextLine());
                    break;

                case 4:
                    System.out.print("Enter ID: ");
                    String uid = sc.nextLine();

                    System.out.print("New Name: ");
                    String uname = sc.nextLine();

                    System.out.print("New Age: ");
                    int uage = sc.nextInt();
                    sc.nextLine();

                    System.out.print("New Course: ");
                    String ucourse = sc.nextLine();

                    System.out.print("New Email: ");
                    String uemail = sc.nextLine();

                    service.updateStudent(uid, uname, uage, ucourse, uemail);
                    break;

                case 5:
                    System.out.print("Enter ID: ");
                    service.deleteStudent(sc.nextLine());
                    break;

                case 6:
                    System.out.println("Exit...");
                    break;

                default:
                    System.out.println("Invalid Choice");
            }

        } while (choice != 6);

        sc.close();
    }
}