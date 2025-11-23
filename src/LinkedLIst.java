import java.util.Collections;
import java.util.LinkedList;

public class LinkedLIst {
    static void linkedList() { // this is use for stack and queue also in linkedlist
        LinkedList<String> linkedList = new LinkedList<>();
        linkedList.push("A"); // last in first out
        linkedList.push("B");
        linkedList.push("C");
        linkedList.push("D");
        linkedList.push("E");
        linkedList.pop();
        System.out.println(linkedList);
    }

    static void linkedListOffer() {
        LinkedList<String> linkedList = new LinkedList<>();
        linkedList.offer("A"); // first in first out
        linkedList.offer("B");
        linkedList.offer("C");
        linkedList.offer("D");
        linkedList.offer("E");
        linkedList.poll();
        System.out.println(linkedList);
    }
    static void addAndRemove() {
        LinkedList<String> linkedList = new LinkedList<>();
        linkedList.offer("A");
        linkedList.offer("B");
        linkedList.offer("C");
        linkedList.offer("D");
        linkedList.offer("F");
        linkedList.add(4,"E");
        System.out.println(linkedList);
        linkedList.remove("E");
        System.out.println(linkedList.indexOf("A"));
        System.out.println(linkedList);
    }
    static void someLinkedListMethods() {
        LinkedList<String> linkedList = new LinkedList<>();
        linkedList.offer("A");
        linkedList.offer("B");
        linkedList.offer("C");
        linkedList.offer("D");
        linkedList.offer("F");
        linkedList.add(4,"E");
        linkedList.addFirst("0");
        linkedList.addLast("G");
        String First = linkedList.removeFirst();
        String Last = linkedList.removeLast();
        System.out.println(First);
        System.out.println(Last);
        System.out.println(linkedList);
    }
    public static void main(String[] args) {
        linkedList();
        System.out.println();
        linkedListOffer();
        System.out.println();
        addAndRemove();
        System.out.println();
        someLinkedListMethods();
    }
}
