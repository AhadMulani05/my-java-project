import java.util.ArrayDeque;
import java.util.Deque;

public class ArrayDequeues {
    public static void main(String[] args) {
        Deque<Integer> dq = new ArrayDeque<>();

        dq.push(10);
        dq.push(20);
        dq.push(30);

        System.out.println(dq);

        System.out.println(dq.peek());

        System.out.println(dq.pop());

        System.out.println(dq);
    }
}
