import java.util.Vector;

public class Vectors {
    public static void main(String[] args) {
        Vector<Integer> number = new Vector();

        number.add(10);
        number.add(20);
        number.add(30);
        number.add(40);
        number.add(50);

        System.out.println(number);

        System.out.println(number.getFirst());

        System.out.println(number.getLast());

        System.out.println(number.size());

        System.out.println(number.capacity());

        number.remove(2);

        System.out.println(number);
    }
}
