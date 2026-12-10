import java.util.LinkedList;
import java.util.Queue;

public class Queues {
    public static void main(String[] args) {
        Queue<String> queue = new LinkedList<>();

        queue.offer("Ahad");
        queue.offer("Rahul");
        queue.offer("Atharava");

        System.out.println(queue);

        System.out.println(queue.peek());

        System.out.println(queue.poll());

        System.out.println(queue);

        Queue<Integer> q = new LinkedList<>();

        q.offer(40);
        q.offer(20);
        q.offer(10);
        q.offer(30);

        System.out.println(q);
    }
}
