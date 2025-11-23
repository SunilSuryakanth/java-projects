import java.util.*;

public class QueueAndPriority {
    static void queue() { // this is the first in and first out data structure (Fifo)
        Queue<Double> queue = new LinkedList<>();
        queue.offer(2.5);
        queue.offer(3.5);
        queue.offer(1.8);
        queue.offer(23.3);
        queue.offer(2.0);
        while (!queue.isEmpty()) {
            System.out.println(queue.poll());
        }
    }
    static void priorityQueue() { // this is priority queue small element first print then so on
        Queue<Double> queue = new PriorityQueue<>();
        queue.offer(2.5);
        queue.offer(3.5);
        queue.offer(1.8);
        queue.offer(23.3);
        queue.offer(2.0);
        while (!queue.isEmpty()) {
            System.out.println(queue.poll());
        }
    }
    static void priorityQueueReverse() { // this is priority queue in reverse order first print
        Queue<Double> queue = new PriorityQueue<>(Collections.reverseOrder());
        queue.offer(2.5);
        queue.offer(3.5);
        queue.offer(1.8);
        queue.offer(23.3);
        queue.offer(2.0);
        while (!queue.isEmpty()) {
            System.out.println(queue.poll());
        }
    }
    static void charPriority() {
        Queue<Character> queue = new PriorityQueue<>();
        queue.offer('B');
        queue.offer('A');
        queue.offer('D');
        queue.offer('M');
        queue.offer('F');
        while (!queue.isEmpty()) {
            System.out.println(queue.poll());
        }
    }
    static void charPriorityReverse() {
        Queue<Character> queue = new PriorityQueue<>(Collections.reverseOrder());
        queue.offer('B');
        queue.offer('A');
        queue.offer('D');
        queue.offer('M');
        queue.offer('F');
        while (!queue.isEmpty()) {
            System.out.println(queue.poll());
        }
    }
    public static void main(String[] args) {
        queue();
        System.out.println();
        priorityQueue();
        System.out.println();
        priorityQueueReverse();
        System.out.println();
        charPriority();
        System.out.println();
        charPriorityReverse();
    }
}
