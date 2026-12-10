import java.util.Comparator;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.TreeSet;

class Employee implements Comparable<Employee> {
    int id;
    String name;

    Employee(int id, String name) {
        this.id = id;
        this.name = name;
    }

    @Override
    public int compareTo(Employee other) {
        return this.id - other.id;
    }

    @Override
    public String toString() {
        return id + " " + name;
    }
}

public class Sets {
    public static void main(String[] args) {
        TreeSet<Employee> set = new TreeSet<>();

        set.add(new Employee(103, "Rahul"));
        set.add(new Employee(102, "Atharva"));
        set.add(new Employee(101, "Ahad"));

        System.out.println(set);


//        TreeSet<Integer> set = new TreeSet<>();
//
//        set.add(10);
//        set.add(20);
//        set.add(30);
//        set.add(40);
//
//        System.out.println(set.first());
//        System.out.println(set.last());
//        System.out.println(set.higher(20));
//        System.out.println(set.lower(30));
//        System.out.println(set.ceiling(25));
//        System.out.println(set.floor(25));


//        TreeSet<Integer> set = new TreeSet<>(Comparator.reverseOrder());
//
//        set.add(10);
//        set.add(40);
//        set.add(20);
//        set.add(30);
//        set.add(10);
//
//        System.out.println(set);



//        LinkedHashSet<Integer> set = new LinkedHashSet<>();
//
//        set.add(10);
//        set.add(20);
//        set.add(30);
//        set.add(40);
//        set.add(10);
//
//        System.out.println(set);




//        HashSet<Integer> set = new HashSet<>();
//
//        set.add(10);
//        set.add(20);
//        set.add(30);
//        set.add(40);
//
//        System.out.println(set);
//
//        System.out.println(set.contains(30));
//
//        set.remove(30);
//
//        System.out.println(set);
    }
}