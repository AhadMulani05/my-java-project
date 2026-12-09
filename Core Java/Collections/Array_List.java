import java.lang.reflect.Array;
import java.util.ArrayList;

public class Array_List {
    public static void main(String[] args) {
        ArrayList<String> students = new ArrayList<>();

        students.add("Ahad");
        students.add("Atharva");
        students.add("Sarthak");
        students.add("Dhiraj");

        students.add(1, "Aman");

        System.out.println(students.get(0));

        students.set(2, "Pratik");

        students.remove(4);

        System.out.println(students.contains("Ahad"));

        System.out.println(students.indexOf("Atharva"));

        System.out.println(students);

        System.out.println(students.size());
    }
}
