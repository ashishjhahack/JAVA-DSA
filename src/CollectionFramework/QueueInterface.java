package CollectionFramework;

import java.util.*;


public class QueueInterface {
    public static void dequeMtd(){
        Deque<Integer> dq = new ArrayDeque<>();
        dq.addFirst(1);
        dq.add(2);
        dq.add(3);
        dq.addLast(4);
        dq.add(5);
        System.out.println(dq);
        System.out.println(dq.peekLast());
        dq.poll();
        dq.pollLast();
        System.out.println(dq);
    }
    public static void priorityQueueMtd(){
        PriorityQueue<Integer> pq = new PriorityQueue<>();   // min pq
                                                             // It will print smallest element
        pq.add(10);
        pq.add(5);
        pq.add(7);
        System.out.println(pq.peek());    // 5  --> It prioritse only the first element
        System.out.println(pq);
        System.out.println(pq.poll());    // 5
        System.out.println(pq);
        System.out.println(pq.peek());    // 7
        System.out.println();


        // Also we can make max priority Queue
        PriorityQueue<Integer> pqMax = new PriorityQueue<>(Comparator.reverseOrder());   // like this
        pqMax.add(10);
        pqMax.add(5);
        pqMax.add(7);
        System.out.println(pqMax.peek());
        System.out.println(pqMax);
    }
    public static void queueLLMtd(){
        LinkedList<Integer> q = new LinkedList<>();
        q.offer(1);
        q.offer(2);
        q.offer(3);
        q.offer(3);
        q.offer(4);
        System.out.println(q);
        System.out.println(q.peek());
        q.poll();
        System.out.println(q);
        System.out.println(q.size());
        System.out.println();

    }
    public static void main(String[] args) {
//        queueLLMtd();
       priorityQueueMtd();
//       dequeMtd();
    }
}
