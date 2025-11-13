import java.util.Scanner;
import java.util.ArrayList;

class Student {
    int studentId;
    String name;
    String email;

    Student(int studentId, String name, String email) {
        this.studentId = studentId;
        this.name = name;
        this.email = email;
    }

    void courseRegister(int courseId) {
        boolean check = false;

        // Check if the course is existed
        for (int i = 0; i < Main.courses.size(); i++) {
            if (Main.courses.get(i).courseId == courseId) {
                Main.courses.get(i).addStudent(this);

                System.out.println(Main.courses.get(i).students.get(0).name);

                // Set the course as found
                check = true;

                break;
            }
        }

        // If the course doesn't exist
        if (!check) {
            System.out.println("    The desired course doesn't exist!");
        }
    }

    void courses() {
        System.out.println("Testing");
    }
}

class Instructor {
    int instructorId;
    String name;
    String speciality;

    Instructor(int instructorId, String name, String speciality) {
        this.instructorId = instructorId;
        this.name = name;
        this.speciality = speciality;
    }

    void assignCourse(int courseIs) {
        System.out.println("Testing");
    }

    void showCourses() {
        System.out.println("Testing");
    }
}

class Course {
    int courseId;
    String title;
    String description;
    ArrayList<Student> students = new ArrayList<>();

    Course(int courseId, String title, String description) {
        this.courseId = courseId;
        this.title = title;
        this.description = description;
    }

    void addStudent(Student st) {
        this.students.add(st);
    }

    void assignInstructor() {
        System.out.println("Testing");
    }

    void showDetails() {
        System.out.println("Testing");
    }
}

public class Main {
    static String choice;
    static boolean loopCheck = true;
    static ArrayList<Student> students = new ArrayList<>();
    static ArrayList<Instructor> instructors = new ArrayList<>();
    static ArrayList<Course> courses = new ArrayList<>();

    static Scanner scanner = new Scanner(System.in);

    // Display Menu Method
    static void menu() {
        System.out.println("1. Add a student");
        System.out.println("2. Add an instructor");
        System.out.println("3. Add a course");
        System.out.println("4. Register a student to a course");
        System.out.println("5. Assign an instructor to a course");
        System.out.println("6. Display a course's details");
        System.out.println("7. Quit");

        System.out.print("Enter your choice: ");
        choice = scanner.nextLine();
    }

    // Add a new student method
    static void addStudent() {
        int id = students.size() + 1;

        System.out.print("Enter the student name: ");
        String name = scanner.nextLine();

        System.out.print("Enter the student email: ");
        String email = scanner.nextLine();


        Student st = new Student(id, name, email);

        students.add(st);

        System.out.println("    The students has been added successfully, and his/her id is: " + id);
    }

    // Add a new instructor method
    static void addInstructor() {
        int id = instructors.size() + 1;

        System.out.print("Enter the instructor name: ");
        String name = scanner.nextLine();

        System.out.print("Enter the instructor speciality: ");
        String speciality = scanner.nextLine();


        Instructor in = new Instructor(id, name, speciality);

        instructors.add(in);

        System.out.println("    The instructor has been added successfully, and his/her id is: " + id);
    }

    // Add a new course
    static void addCourse() {
        int id = courses.size() + 1;

        System.out.print("Enter the course title: ");
        String title = scanner.nextLine();

        System.out.print("Enter the course description: ");
        String desc = scanner.nextLine();


        Course in = new Course(id, title, desc);

        courses.add(in);

        System.out.println("    The course has been added successfully, and its id is: " + id);
    }

    // Register a student to a course Method
    static void registerStudent() {
        System.out.print("Enter the student id: ");
        int id = Integer.parseInt(scanner.nextLine());
        boolean check = false;

        // Check if the student is registered
        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).studentId == id) {
                System.out.print("Enter the course id: ");
                int courseID = Integer.parseInt(scanner.nextLine());

                students.get(i).courseRegister(courseID);

                // Set course as found
                check = true;

                break;
            }
        }

        // If the student is not registered yet
        if (!check) {
            System.out.println("    The student is not registered yet!");
        }
    }

    public static void main(String[] args) {
        // Start the program:
        System.out.println("=== Course Management Menu ===");

        menu();

        while (choice != "7") {
            switch (choice) {
                case "1":
                    addStudent();
                    break;
                case "2":
                    addInstructor();
                    break;
                case "3":
                    addCourse();
                    break;
                case "4":
                    registerStudent();
                    break;
                case "5":
                    // code block
                    break;
                case "6":
                    // code block
                    break;
                case "7":
                    // code block
                    break;
                default:
                    System.out.println("    Your choice doesn't exists, choose another");
            }

            menu();
        }


        scanner.close();

    }
}
