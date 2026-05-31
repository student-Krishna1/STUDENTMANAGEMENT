import java.util.*;
import java.util.stream.Collectors;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class StudentService {

    ArrayList<Student> students =
            new ArrayList<>();

    // Add Student
    public void addStudent(Student s)
            throws InvalidStudentException {

        if (s.getMarks() < 0 ||
                s.getMarks() > 100) {

            throw new InvalidStudentException(
                    "Marks should be between 0 and 100");
        }

        students.add(s);

        System.out.println("Student Added");
    }

    // View Students
    public void viewStudents() {

        if (students.isEmpty()) {
            System.out.println("No students found");
            return;
        }

        for (Student s : students) {
            System.out.println(s);
        }
    }

    // Search Student
    public void searchStudent(String name) {

        boolean found = false;

        for (Student s : students) {

            if (s.getName()
                    .equalsIgnoreCase(name)) {

                System.out.println(s);

                found = true;
            }
        }

        if (!found) {
            System.out.println(
                    "Student not found");
        }
    }

    // Sort Students
    public void sortStudents() {

        Collections.sort(
                students,
                Comparator.comparing(
                        Student::getMarks));

        System.out.println(
                "Students Sorted");

        for (Student s : students) {
            System.out.println(s);
        }
    }

    // Top Students using Streams
    public void topStudents() {

        List<Student> top =
                students.stream()
                        .filter(s ->
                                s.getMarks() > 75)
                        .collect(Collectors.toList());

        System.out.println(
                "Top Students:");

        for (Student s : top) {
            System.out.println(s);
        }
    }

    // Remove Duplicates
    public void removeDuplicates() {

        Set<Student> unique =
                new HashSet<>(students);

        students =
                new ArrayList<>(unique);

        System.out.println(
                "Duplicates Removed");
    }

    // Save To File
    public void saveToFile() {

        try {

            FileWriter writer =
                    new FileWriter(
                            "students.txt");

            for (Student s : students) {

                writer.write(
                        s.getId() + "," +
                                s.getName() + "," +
                                s.getMarks() + "\n");
            }

            writer.close();

            System.out.println(
                    "Data Saved");

        }
        catch (IOException e) {

            System.out.println(
                    "File Error");
        }
    }

    // Load From File
    public void loadFromFile() {

        try {

            File file =
                    new File("students.txt");

            Scanner fileScanner =
                    new Scanner(file);

            while (fileScanner.hasNextLine()) {

                String line =
                        fileScanner.nextLine();

                String[] data =
                        line.split(",");

                int id =
                        Integer.parseInt(data[0]);

                String name =
                        data[1];

                double marks =
                        Double.parseDouble(data[2]);

                students.add(
                        new Student(
                                id,
                                name,
                                marks));
            }

            fileScanner.close();

            System.out.println(
                    "Data Loaded");

        }
        catch (Exception e) {

            System.out.println(
                    "Error Loading File");
        }
    }
}