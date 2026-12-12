import java.util.ArrayList;
import java.util.List;

public class MarksManager {
    private final List<Student> students = new ArrayList<>();

    public boolean addStudent(String id, String name) {
        if (findStudent(id) != null) return false;   // duplicate ID
        students.add(new Student(id, name));
        return true;
    }

    public Student findStudent(String id) {
        for (Student s : students) {
            if (s.getId().equalsIgnoreCase(id)) return s;
        }
        return null;
    }

    public boolean removeStudent(String id) {
        Student s = findStudent(id);
        return s != null && students.remove(s);
    }

    public void showAll() {
        if (students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }
        for (Student s : students) s.printReport();
    }

    public void showTopStudent() {
        Student top = null;
        for (Student s : students) {
            if (top == null || s.getAverage() > top.getAverage()) top = s;
        }
        if (top == null) System.out.println("No students found.");
        else {
            System.out.println("Top student:");
            top.printReport();
        }
    }
}