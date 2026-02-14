import java.util.HashMap;
import java.util.Map;

public class Main {

    public static void main(String[] args) {

        Studentmanager manager = new Studentmanager();
        Map<Integer, String> students = new HashMap<>();

        try {


            manager.addStudent(students, 1, "Alice");
            manager.addStudent(students, 2, "Bob");
            manager.addStudent(students, 5, "John");


            try {
                manager.addStudent(students, -1, "Invalid Student");
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
             }


            try {
                manager.addStudent(students, 3, "");
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }
            try {
                manager.addStudent(students, 4, null);
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
              }


            manager.searchStudent(students, 2);
            manager.searchStudent(students, 100);


            manager.removeStudent(students, 1);
            manager.removeStudent(students, 100);


            Map<Integer, String> sorted = manager.sortStudents(students);
            System.out.println("Sorted Students: " + sorted);

            
            manager.findStudentWithHighestId(students);
            manager.findStudentWithLowestId(students);

        }
        catch (Exception e) {
            System.out.println("Unexpected error: " + e.getMessage());
        }
        finally {
            System.out.println("Program execution completed.");
        }
    }
}