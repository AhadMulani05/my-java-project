import java.util.Calendar;

@FunctionalInterface
interface MyInterface {
    int add(int a, int b);
}

public class Practice {
    public static void main(String[] args) {
        MyInterface obj = (a, b) -> a + b;

        System.out.println(obj.add(10, 20));
    }
}
