import java.util.Stack;

public class Stacks {
    public static void main(String[] args) {
        Stack<String> s = new Stack<>();

        s.push("Java");
        s.push("Spring");
        s.push("SQL");

        System.out.println(s);

        System.out.println(s.peek());

        System.out.println(s.pop());

        System.out.println(s);

        System.out.println(s.search("Java"));

        System.out.println(s.empty());
    }
}
