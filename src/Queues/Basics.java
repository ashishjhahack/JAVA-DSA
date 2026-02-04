package Queues;


import java.util.*;

public class Basics {
    public static void main(String[] args) {
//        Queue<Integer> q = new ArrayDeque<>();
                      // OR
        Queue<Integer> q = new LinkedList<>();
        System.out.println(q.isEmpty());
        q.add(1);
        q.add(2);
        q.add(3);
        q.add(4);
        q.add(5);
        System.out.println(q);
        System.out.println(q.size());    // length of the queue

        q.remove();    // remove the first element
        System.out.println(q);

        q.poll();      // same like remove
        System.out.println(q);

        System.out.println(q.peek());     // display the front element
        System.out.println(q.element());   // both are same
    }
}
