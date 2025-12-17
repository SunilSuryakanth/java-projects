package educationalPurpose;
import java.util.*;

public class TestLists {
    public static void main(String[] args) {
        TestLists t = new TestLists(3);
        System.out.println("is Empty is: " + t.isEmpty());
        t.add("Sunil");
        t.add(3);
        t.add(3.4f);
        t.add('A');
        System.out.println("Searched the data in index is: " + t.search('A'));
        System.out.println(t.toString());
        t.inset(2,"Koule");
        System.out.println(t.toString());
        t.delete(3);
        System.out.println(t.toString());
        System.out.println("Size is: " +t.size);
        System.out.println("Capacity is: " + t.capacity);
        System.out.println(t.isEmpty());
        System.out.println();
        stack();
        queue();
        priorityQueue();
        System.out.println();
        reversePriority();
    }
    int size;
    int capacity = 10;
    Object arr[];
    TestLists() {
        this.arr = new Object[capacity];
    }
    TestLists(int capacity) {
        this.capacity = capacity;
        this.arr = new Object[capacity];
    }
    public void add(Object data) {
        if (size >= capacity) {
            grow();
        }
        arr[size] = data;
        size++;
    }
    public void grow() {
       int newCapacity = (int) (capacity*2);
       Object[] newArr = new Object[newCapacity];
       for (int i=0; i<size; i++) {
           newArr[i] = arr[i];
       }
       arr = newArr;
       capacity  = newCapacity;
    }
    public void shrink() {
        int newCapacity = (int) (capacity/2);
        Object[] newArr = new Object[newCapacity];
        for (int i=0; i<size; i++) {
            newArr[i] = arr[i];
        }
        arr = newArr;
        capacity  = newCapacity;

    }
    public void inset(int index,Object data) {
        if (size >= capacity) {
            grow();
        }
        for (int i=size; i>index; i--) {
            arr[i] = arr[i-1];
        }
        arr[index] = data;
        size++;
    }
    public void delete(Object data) {
        for (int i=0; i<size; i++) {
            if (arr[i] == data) {
                for (int j=0; j<(size-i-1); j++) {
                    arr[i+j] = arr[i+j+1];
                }
                arr[size-1] = null;
                size--;
                if (size<=(int)(capacity/2)) {
                    shrink();
                }
                break;
            }
        }
    }
    public boolean isEmpty() {
        return size ==0;
    }
    public int search(Object data) {
        for (int i=0; i<size; i++) {
            if (arr[i] == data) {
                return i;
            }
        }
        return -1;
    }
    public String toString() {
        String str = "";
        for (int i=0; i<capacity; i++) {
            str = str + arr[i] + ", ";
        }
        if (str != "") {
            str = "[" + str.substring(0,str.length()-2) + "]";
        } else {
            System.out.println(str = "[]");
        }
        return str;
    }
    public static void stack() { // this is last in last out
        Stack<Integer> stack = new Stack<>();
        stack.push(3);
        stack.push(2);
        stack.push(4);
        stack.push(6);
        int a =stack.pop();
        int b = stack.pop();
        System.out.println("Removed elements is: " + a + " " + b);
        System.out.println("Remains is stack elements is: " + stack);
    }
    public static void queue() { // this is first in first out
        Queue<String> queue = new LinkedList<>();
        queue.offer("A");
        queue.offer("B");
        queue.offer("C");
        queue.offer("D");
        queue.offer("E");
        queue.poll();
        System.out.println(queue);
    }
    public static void priorityQueue() {
        Queue<Character> queue = new PriorityQueue<>();
        queue.offer('A');
        queue.offer('B');
        queue.offer('C');
        queue.offer('D');
        queue.offer('E');
        String str = "";
        while (!queue.isEmpty()) {
            System.out.print(queue.poll()+ " ");
        }
    }
    public static void reversePriority() {
        Queue<Character> queue = new PriorityQueue<>(Collections.reverseOrder());
        queue.offer('A');
        queue.offer('B');
        queue.offer('C');
        queue.offer('D');
        queue.offer('E');
        queue.offer('F');
        while (!queue.isEmpty()) {
            System.out.print(queue.poll() + " ");
        }
    }
}
