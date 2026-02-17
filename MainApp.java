import java.util.*;

public class MainApp {

    public static void main(String[] args) {

        List<Student> list = new ArrayList<>();

        list.add(new Student(1,"Dileep",80));
        list.add(new Student(2,"Manoj",90));
        list.add(new Student(3,"Lahari",85));

        SaveStudents.saveToFile(list);

        List<Student> newList = SaveStudents.loadFromFile();

        for(Student s : newList){
            System.out.println(s);
        }
    }
}