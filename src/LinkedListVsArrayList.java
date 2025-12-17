import java.util.ArrayList;
import java.util.LinkedList;

public class LinkedListVsArrayList {
    public static void main(String[] args) {
        LinkedList<Integer> linkedList = new LinkedList<Integer>();
        ArrayList<Integer> arrayList= new ArrayList<Integer>();

        long startTime;
        long endTime;
        long elapsedTime;
        for (int i=0; i<100000; i++) {
            arrayList.add(i);
            linkedList.add(i);
        }
        // this is for linked list
        startTime = System.nanoTime();
        //linkedList.get(0);
        // linkedList.get(99999);
        linkedList.remove(0); // here one place the linked list take less time
        endTime = System.nanoTime(); // other wise linked list always slow then arrayList
        elapsedTime = endTime-startTime;
        System.out.println("LinkedList:\t" + elapsedTime + " nanoSecond");

        //this is for array list

        startTime = System.nanoTime();
       // arrayList.get(0);
        // arrayList.get(99999);
        arrayList.remove(0); // here on place array list take high time
        endTime = System.nanoTime(); // other wise array list more faster then linked list
        elapsedTime = endTime-startTime;
        System.out.println("ArrayList:\t" + elapsedTime + " nanoSecond");
    }
}
