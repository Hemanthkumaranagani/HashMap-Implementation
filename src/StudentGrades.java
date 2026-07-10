import java.util.HashMap;
import java.util.Map;

public class StudentGrades {

    private HashMap<String, Integer> students = new HashMap<>();

    // Add student
    public void addStudent(String name, int grade) {
        students.put(name, grade);
    }

    // Retrieve grade
    public void getGrade(String name) {
        if (students.containsKey(name)) {
            System.out.println(name + "'s Grade: " + students.get(name));
        } else {
            System.out.println(name + " not found.");
        }
    }

    // Update grade
    public void updateGrade(String name, int grade) {
        if (students.containsKey(name)) {
            students.put(name, grade);
            System.out.println(name + "'s grade updated.");
        } else {
            System.out.println(name + " not found.");
        }
    }

    // Display all students
    public void displayStudents() {
        System.out.println("\nStudent Grades:");
        for (Map.Entry<String, Integer> entry : students.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
    }
}