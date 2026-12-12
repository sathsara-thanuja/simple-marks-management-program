import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        MarksManager manager = new MarksManager();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n<------------ Marks Management System ----------------------->");
            System.out.println("1. Add student");
            System.out.println("2. Add / update mark");
            System.out.println("3. View student report");
            System.out.println("4. View all students");
            System.out.println("5. Show top student");
            System.out.println("6. Remove student");
            System.out.println("0. Exit");
            System.out.print("Choose: ");
            String choice = sc.nextLine().trim();

            try {
                switch (choice) {
                    case "1" -> {
                        System.out.print("ID: ");
                        String id = sc.nextLine().trim();
                        System.out.print("Name: ");
                        String name = sc.nextLine().trim();
                        System.out.println(manager.addStudent(id, name) ? "Student added." : "ID already exists.");
                    }
                    case "2" -> {
                        System.out.print("Student ID: ");
                        Student s = manager.findStudent(sc.nextLine().trim());
                        if (s == null) { System.out.println("Student not found."); break; }
                        System.out.print("Subject: ");
                        String subject = sc.nextLine().trim();
                        System.out.print("Score (0-100): ");
                        double score = Double.parseDouble(sc.nextLine().trim());
                        s.addMark(subject, score);
                        System.out.println("Mark saved.");
                    }
                    case "3" -> {
                        System.out.print("Student ID: ");
                        Student s = manager.findStudent(sc.nextLine().trim());
                        if (s == null) System.out.println("Student not found.");
                        else s.printReport();
                    }
                    case "4" -> manager.showAll();
                    case "5" -> manager.showTopStudent();
                    case "6" -> {
                        System.out.print("Student ID: ");
                        System.out.println(manager.removeStudent(sc.nextLine().trim()) ? "Removed." : "Student not found.");
                    }
                    case "0" -> { System.out.println("Bye!"); return; }
                    default -> System.out.println("Invalid option.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}