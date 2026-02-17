import java.io.*;
import java.util.*;

public class SaveStudents {

    public static void saveToFile(List<Student> list) {

        try (BufferedWriter bw = new BufferedWriter(new FileWriter("data/students.txt"))) {

            for (Student s : list) {
                bw.write(s.id + "," + s.name + "," + s.marks);
                bw.newLine();
            }

            System.out.println("Saved Successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static List<Student> loadFromFile() {

        List<Student> list = new ArrayList<>();

        File file = new File("students.txt");

        if (!file.exists()) {
            return list;
        }

        try (BufferedReader br =
                     new BufferedReader(new FileReader(file))) {

            String line;

            while ((line = br.readLine()) != null) {

                String[] data = line.split(",");

                int id = Integer.parseInt(data[0]);
                String name = data[1];
                int marks = Integer.parseInt(data[2]);

                list.add(new Student(id, name, marks));
            }

            System.out.println("Loaded Successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}