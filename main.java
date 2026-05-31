import java.util.Scanner;

public class main {

    public static void main(String[] args) {

        Scanner sc =
                new Scanner(System.in);

        StudentService service =
                new StudentService();

        int choice;

        do {

            System.out.println(
                    "\n----- MENU -----");

            System.out.println(
                    "1. Add Student");

            System.out.println(
                    "2. View Students");

            System.out.println(
                    "3. Search Student");

            System.out.println(
                    "4. Sort Students");

            System.out.println(
                    "5. Top Students");

            System.out.println(
                    "6. Remove Duplicates");

            System.out.println(
                    "7. Save To File");

            System.out.println(
                    "8. Load From File");

            System.out.println(
                    "9. Exit");

            System.out.print(
                    "Enter choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:

                    System.out.print(
                            "Enter ID: ");

                    int id =
                            sc.nextInt();

                    sc.nextLine();

                    System.out.print(
                            "Enter Name: ");

                    String name =
                            sc.nextLine();

                    System.out.print(
                            "Enter Marks: ");

                    double marks =
                            sc.nextDouble();

                    Student s =
                            new Student(
                                    id,
                                    name,
                                    marks);

                    try {

                        service.addStudent(s);
                    }
                    catch (
                            InvalidStudentException e) {

                        System.out.println(
                                e.getMessage());
                    }

                    break;

                case 2:

                    service.viewStudents();

                    break;

                case 3:

                    sc.nextLine();

                    System.out.print(
                            "Enter name to search: ");

                    String searchName =
                            sc.nextLine();

                    service.searchStudent(
                            searchName);

                    break;

                case 4:

                    service.sortStudents();

                    break;

                case 5:

                    service.topStudents();

                    break;

                case 6:

                    service.removeDuplicates();

                    break;

                case 7:

                    service.saveToFile();

                    break;

                case 8:

                    service.loadFromFile();

                    break;

                case 9:

                    System.out.println(
                            "Exiting...");

                    break;

                default:

                    System.out.println(
                            "Invalid Choice");
            }

        } while (choice != 9);

        sc.close();
    }
}