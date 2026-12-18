import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;

public class ConsumerFunctionalInterface {
    public static void main(String[] args) {
        Consumer<String> print = name -> System.out.println("Hello " + name);

        print.accept("Ahad");

        Consumer<Integer> sqr = num -> System.out.println(num * num);

        sqr.accept(5);
        sqr.accept(10);

        List<String> list = Arrays.asList("Ahad", "Rihaj", "Sajida", "Aytesha");

        Consumer<String> names = str -> System.out.println(str);

        list.forEach(names);

        //andThen()
        Consumer<String> first = str -> System.out.println("Hello " + str);
        Consumer<String> second = str -> System.out.println("Welcome to Java");
        Consumer<String> result = first.andThen(second);
        result.accept("Ahad");

    }
}
