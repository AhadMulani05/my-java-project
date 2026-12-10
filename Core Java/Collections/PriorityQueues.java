import java.util.Comparator;
import java.util.PriorityQueue;

public class PriorityQueues {
    public static void main(String[] args) {
        PriorityQueue<Integer> queue = new PriorityQueue<>(Comparator.reverseOrder());

        queue.offer(10);
        queue.offer(40);
        queue.offer(30);
        queue.offer(20);

        System.out.println(queue);
    }
}
