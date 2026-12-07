import java.io.FileReader;
import java.io.IOException;

public class Practice1 {

    public static void readFile() throws IOException {
        FileReader fr = new FileReader("Practiceing.java");

        System.out.println("Filed opened");
    }

    public static void method3() {
        int result = 10 / 0;
    }
    public static void method2() {
        method3();
    }
    public static void method1() {
        method2();
    }

    public static void main(String[] args) {
//        int a = 10;
//
//        if(a > 5) {
//            throw new IllegalArgumentException("More than 5");
//        }

        try {
            int b = 10;

            System.out.println(b);
        }
        catch (ArithmeticException e) {
            System.out.println("Error Occur in these file");
        }
        catch (Exception e) {
            System.out.println("Main error");
        }

        try {
            readFile();
        }
        catch (IOException e) {
            System.out.println("File not found");
        }

        try {
            method1();
        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }
}