public class Main {

    public static void main(String[] args) {

        StudentGrades sg = new StudentGrades();

        sg.addStudent("Alice", 85);
        sg.addStudent("Bob", 90);
        sg.addStudent("Charlie", 78);

        sg.displayStudents();

        sg.getGrade("Bob");

        sg.updateGrade("Bob", 95);

        sg.displayStudents();
    }
}