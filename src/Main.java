import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ResultService service = new ResultService();

        while (true) {
            System.out.println("\n=== Student Result Management ===");
            System.out.println("1. Add Student");
            System.out.println("2. Display All Results");
            System.out.println("3. Search Student by ID");
            System.out.println("4. Exit");
            System.out.print("Choose option: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Department: ");
                    String dept = sc.nextLine();

                    int[] marks = new int[5];
                    System.out.println("Enter marks of 5 subjects:");
                    for (int i = 0; i < 5; i++) {
                        marks[i] = sc.nextInt();
                    }

                    Student s = new Student(id, name, dept, marks);
                    service.addStudent(s);
                    break;

                case 2:
                    service.displayAll();
                    break;

                case 3:
                    System.out.print("Enter Student ID: ");
                    int searchId = sc.nextInt();
                    service.searchById(searchId);
                    break;

                case 4:
                    System.out.println("Thank you!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}