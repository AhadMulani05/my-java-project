import java.util.InputMismatchException;

public class Practice {
    public static void main(String[] args) {
        int a = 10;
        int b = 0;

        try {
            int result = a / b;
            System.out.println(result);
        }
        catch (Exception     e) {
            System.out.println(e);
        }

        System.out.println("Program is end");
    }
}
