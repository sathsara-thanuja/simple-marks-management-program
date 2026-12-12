import java.util.ArrayList;
import java.util.List;

public class Student {
    private final String id;
    private String name;
    private final List<Mark> marks = new ArrayList<>();

    public Student(String id, String name) {
        this.id = id;
        this.name = name;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public List<Mark> getMarks() { return marks; }

    public void addMark(String subject, double score) {
        for (Mark m : marks) {
            if (m.getSubject().equalsIgnoreCase(subject)) {
                m.setScore(score);   // update if subject already exists
                return;
            }
        }
        marks.add(new Mark(subject, score));
    }

    public double getAverage() {
        if (marks.isEmpty()) return 0;
        double total = 0;
        for (Mark m : marks) total += m.getScore();
        return total / marks.size();
    }

    public String getGrade() {
        double avg = getAverage();
        if (avg >= 75) return "A";
        if (avg >= 65) return "B";
        if (avg >= 50) return "C";
        if (avg >= 40) return "S";
        return "F";
    }

    public void printReport() {
        System.out.println("\nID: " + id + " | Name: " + name);
        System.out.println("---------------------------");
        if (marks.isEmpty()) {
            System.out.println("No marks added yet.");
        } else {
            for (Mark m : marks) System.out.println(m);
            System.out.printf("Average: %.2f | Grade: %s%n", getAverage(), getGrade());
        }
    }
}