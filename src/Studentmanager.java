import java.util.Map;
import java.util.TreeMap;

public class Studentmanager {


    public void addStudent(Map<Integer, String> students, int studentId, String name) {

        try {

            if (studentId <= 0) {
                throw new IllegalArgumentException("Student ID cannot be zero or negative!");
            }

            if (name == null || name.trim().isEmpty()) {
                throw new IllegalArgumentException("Student name cannot be null or empty!");
            }

            students.put(studentId, name);
            System.out.println("Student added: ID = " + studentId + ", Name = " + name);

        }
        catch (NullPointerException e) {
            System.out.println("Error: Map reference is null.");
        }
    }


    public Map<Integer, String> sortStudents(Map<Integer, String> students) {

        try {
            return new TreeMap<>(students);
        }
        catch (NullPointerException e) {
            System.out.println("Error: Cannot sort null map.");
            return null;
                   }
                 }
    public void searchStudent(Map<Integer, String> students, int studentId) {

        try {

            if (studentId <= 0) {
                throw new IllegalArgumentException("Student ID must be positive.");
            }

            if (students.containsKey(studentId)) {
                System.out.println("Student found: ID = " + studentId +
                        ", Name = " + students.get(studentId));
            } else {
                System.out.println("Student not found.");
                }

                      }
        catch (NullPointerException e) {
            System.out.println("Error: Map is null.");
        }
    }


    public void removeStudent(Map<Integer, String> students, int studentId) {

        try {

            if (studentId <= 0) {
                throw new IllegalArgumentException("Student ID must be positive.");
            }

            if (students.remove(studentId) != null) {
                System.out.println("Student removed successfully.");
            } else {
                System.out.println("Student ID not found.");
            }

        }
        catch (NullPointerException e) {
            System.out.println("Error: Map is null.");
        }
    }


    public void findStudentWithHighestId(Map<Integer, String> students) {

        try {

            TreeMap<Integer, String> sorted = new TreeMap<>(students);

            if (sorted.isEmpty()) {
                throw new IllegalArgumentException("Student list is empty.");
            }

            int highestId = sorted.lastKey();
            System.out.println("Highest ID Student: ID = " + highestId +
                    ", Name = " + sorted.get(highestId));

        }
        catch (NullPointerException e) {
            System.out.println("Error: Map is null.");
        }
    }


    public void findStudentWithLowestId(Map<Integer, String> students) {

        try {

            TreeMap<Integer, String> sorted = new TreeMap<>(students);

            if (sorted.isEmpty()) {
                throw new IllegalArgumentException("Student list is empty.");
            }

            int lowestId = sorted.firstKey();
            System.out.println("Lowest ID Student: ID = " + lowestId +
                    ", Name = " + sorted.get(lowestId));

        }
        catch (NullPointerException e) {
            System.out.println("Error: Map is null.");
        }
    }
}