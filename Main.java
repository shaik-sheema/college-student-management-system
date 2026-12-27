import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

class Student {
    int id;
    String name;
    int age;
    String course;

    Student(int id, String name, int age, String course) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.course = course;
    }

    // Format student data as a comma-separated line for the file
    public String toFileString() {
        return id + "," + name + "," + age + "," + course;
    }
}

public class Main {
    static final String FILE_NAME = "students.txt";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Student> students = loadFromFile();

        while (true) {
            System.out.println("\n===== COLLEGE STUDENT MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1: // ADD STUDENT
                    System.out.print("Enter Student ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    boolean exists = false;
                    for (Student student : students) {
                        if (student.id == id) {
                            exists = true;
                            break;
                        }
                    }

                    if (exists) {
                        System.out.println("Student ID already exists!");
                    } else {
                        System.out.print("Enter Student Name: ");
                        String name = sc.nextLine();
                        System.out.print("Enter Age: ");
                        int age = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Enter Course: ");
                        String course = sc.nextLine();

                        students.add(new Student(id, name, age, course));
                        saveToFile(students);
                        System.out.println("Student added and saved to file!");
                    }
                    break;

                case 2: // VIEW STUDENTS
                    if (students.isEmpty()) {
                        System.out.println("No students found.");
                    } else {
                        for (Student student : students) {
                            System.out.println("ID: " + student.id + " | Name: " + student.name +
                                               " | Age: " + student.age + " | Course: " + student.course);
                        }
                    }
                    break;

                case 3: // SEARCH STUDENT
                    System.out.print("Enter Student ID to search: ");
                    int searchId = sc.nextInt();
                    boolean found = false;

                    for (Student student : students) {
                        if (student.id == searchId) {
                            System.out.println("Student Found -> ID: " + student.id + ", Name: " + student.name +
                                               ", Age: " + student.age + ", Course: " + student.course);
                            found = true;
                            break;
                        }
                    }
                    if (!found) System.out.println("Student not found!");
                    break;

                case 4: // UPDATE STUDENT
                    System.out.print("Enter Student ID to update: ");
                    int updateId = sc.nextInt();
                    sc.nextLine();
                    boolean updated = false;

                    for (Student student : students) {
                        if (student.id == updateId) {
                            System.out.print("Enter New Name: ");
                            student.name = sc.nextLine();
                            System.out.print("Enter New Age: ");
                            student.age = sc.nextInt();
                            sc.nextLine();
                            System.out.print("Enter New Course: ");
                            student.course = sc.nextLine();

                            saveToFile(students);
                            updated = true;
                            System.out.println("Student updated and saved!");
                            break;
                        }
                    }
                    if (!updated) System.out.println("Student not found!");
                    break;

                case 5: // DELETE STUDENT
                    System.out.print("Enter Student ID to delete: ");
                    int deleteId = sc.nextInt();
                    boolean deleted = false;

                    for (int i = 0; i < students.size(); i++) {
                        if (students.get(i).id == deleteId) {
                            students.remove(i);
                            saveToFile(students);
                            deleted = true;
                            System.out.println("Student deleted!");
                            break;
                        }
                    }
                    if (!deleted) System.out.println("Student not found!");
                    break;

                case 6: // EXIT
                    System.out.println("Exiting application...");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    // Write all students to students.txt
    static void saveToFile(ArrayList<Student> students) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(FILE_NAME))) {
            for (Student s : students) {
                writer.println(s.toFileString());
            }
        } catch (IOException e) {
            System.out.println("Error saving data: " + e.getMessage());
        }
    }

    // Load students from students.txt on startup
    static ArrayList<Student> loadFromFile() {
        ArrayList<Student> list = new ArrayList<>();
        File file = new File(FILE_NAME);
        if (!file.exists()) return list;

        try (Scanner fileScanner = new Scanner(file)) {
            while (fileScanner.hasNextLine()) {
                String[] data = fileScanner.nextLine().split(",");
                if (data.length == 4) {
                    int id = Integer.parseInt(data[0]);
                    String name = data[1];
                    int age = Integer.parseInt(data[2]);
                    String course = data[3];
                    list.add(new Student(id, name, age, course));
                }
            }
        } catch (Exception e) {
            System.out.println("Error loading data: " + e.getMessage());
        }
        return list;
    }
}
