import java.io.FileWriter;
import java.io.IOException;
import java.io.File;
import java.util.ArrayList;
import java.util.Scanner;

// Handles saving and loading students from file

class FileHandler {

    // Save students to file
    public static void saveStudents(ArrayList<Student> students) {

        try {
            FileWriter writer = new FileWriter("students.txt");

            for(Student s : students) {
                writer.write(
                        s.getStudentId() + "," +
                        s.getName() + "," +
                        s.getAge() + "," +
                        s.getGrade() + "," +
                        s.getContact() + "\n"
                );
            }

            writer.close();

        } catch(IOException e) {
            System.out.println("Error saving file!");
        }
    }

    // Load students from file
    public static void loadStudents(ArrayList<Student> students) {

        try {

            File file = new File("students.txt");
            if(!file.exists()) return;

            Scanner sc = new Scanner(file);

            while(sc.hasNextLine()) {

                String[] data = sc.nextLine().split(",");

                Student s = new Student(
                        data[1],
                        Integer.parseInt(data[2]),
                        Double.parseDouble(data[3]),
                        data[0],
                        data[4]
                );

                students.add(s);
            }

            sc.close();

        } catch(Exception e) {
            System.out.println("Error loading file!");
        }
    }
}
