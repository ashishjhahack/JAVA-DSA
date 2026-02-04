package Queues;

import org.w3c.dom.Node;

import java.util.*;


public class ArrayImplementationOfQueue {
    public static class QueueA{
        private int r = -1;
        private int f = -1;
        int size = 0;
        private int[] arr = new int[100];     // You can put size a/c to your choices

        public void add(int val){
            if (r == arr.length-1){
                System.out.println("Queue is full");
                return;
            }
            if (f == -1){
                f = r = 0;
                arr[0] = val;
            }
            else {
//              arr[r+1] = val;
//              r++;
                   // OR
                arr[++r] = val;
            }
            size++;
        }
        public int remove(){
            if (size == 0){
                System.out.println("Queue is Empty!");
                return -1;
            }
            f++;              // First move the f forward and then remove the previous
            size--;
            return arr[f-1];
        }
        public int peek(){
            if (size == 0){
                System.out.println("Queue is Empty!");
                return -1;
            }
            return arr[f];
        }
        public void display(){
            if (size == 0){
                System.out.println("Queue is Empty");
            }
            else {
                for (int i = f; i<=r; i++){
                    System.out.print(arr[i] + " ");
                }
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        QueueA q = new QueueA();
        q.add(1);
        q.add(2);
        q.add(3);
        q.add(4);
        q.add(5);
        q.display();
        System.out.println(q.peek());
        q.remove();
        q.display();
        System.out.println(q.size);
    }
}
