import java.util.LinkedList;
import java.util.Queue;

public class QueueDsa {
    public static void main(String[] args) {
        Queue<String> queue = new LinkedList<String>();
        System.out.println(queue.isEmpty());
        queue.offer("sunil");
        queue.offer("balaji");
        queue.offer("suresh");
        queue.offer("mukesh");
        System.out.println(queue);
        System.out.println(queue.size());
        System.out.println(queue.contains("sunil"));
        System.out.println(queue.isEmpty());
        queue.poll();
        System.out.println(queue);
        queue.poll();
        System.out.println(queue);
        queue.poll();
        System.out.println(queue);
        queue.poll();
        System.out.println(queue);
        queue.poll(); // here we dont get excption got - []
        System.out.println(queue);
    }
}
