import java.util.ArrayList;
public class ResultService {
    ArrayList<Student> students = new ArrayList<>();

    public void addStudent(Student s) {
        students.add(s);
        System.out.println("Student added successfully!");
    }

    public void displayAll() {
        if (students.isEmpty()) {
            System.out.println("No records found.");
            return;
        }

        for (Student s : students) {
            printResult(s);
        }
    }

    public void searchById(int id) {
        for (Student s : students) {
            if (s.getId() == id) {
                printResult(s);
                return;
            }
        }
        System.out.println("Student not found!");
    }

    private void printResult(Student s) {
        System.out.println("\n----- RESULT CARD -----");
        System.out.println("ID         : " + s.getId());
        System.out.println("Name       : " + s.getName());
        System.out.println("Department : " + s.getDepartment());
        System.out.println("Total      : " + s.getTotal());
        System.out.println("Percentage : " + s.getPercentage());
        System.out.println("Grade      : " + s.getGrade());
        System.out.println("-----------------------");
    }
}
