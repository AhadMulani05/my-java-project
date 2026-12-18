import java.time.LocalDateTime;
import java.util.Random;
import java.util.function.Supplier;

public class SupplierFunctionalInterface {
    public static void main(String[] args) {
        Supplier<String> message = () -> "Welcome to Java 8";

        System.out.println(message.get());

        Supplier<Integer> randNum = () -> new Random().nextInt(100);

        System.out.println(randNum.get());
        System.out.println(randNum.get());

        Supplier<LocalDateTime> current = () -> LocalDateTime.now();

        System.out.println(current.get());
    }
}
