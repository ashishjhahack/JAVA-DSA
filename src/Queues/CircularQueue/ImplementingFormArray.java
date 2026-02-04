package Queues.CircularQueue;

import java.util.*;

public class ImplementingFormArray {
    public static class CircularQueueA{
        int f = -1;
        int r =-1;
        int size = 0;
        int[] arr = new int[5];
        public void add(int val) throws Exception{
            if (size == arr.length){
                throw new Exception("Queue is Full");
            }
            else if (size == 0){
                f = r = 0;
                arr[0] = val;
            }
            else if(r< arr.length-1){
                arr[++r] = val;
            }
            else if (r == arr.length-1) {
                r = 0;
                arr[0] = val;
            }
            size++;
        }
        public int remove() throws Exception{
            if (size == 0){
                throw new Exception("Queue is Empty");
            }
            else{
                int val = arr[f];
                if (f == arr.length-1) f = 0;
                else f++;
                size--;
                return val;
            }
        }
        public int peek() throws Exception{
            if (size == 0) {
                throw new Exception("Q is E");
            }
            else return arr[f];
        }
        public void display(){
            if (size == 0){
                System.out.println("Queue is Empty");
                return;
            }
            else {
                if (f<= r){
                    for (int i = f; i<= r; i++){
                        System.out.print(arr[i] + " ");
                    }
                    System.out.println();
                }
                if (f>r){
                    for (int i = f; i<arr.length; i++){
                        System.out.print(arr[i]+" ");
                    }

                    for (int i = 0; i<=r;i++){
                        System.out.print(arr[i] + " ");
                    }
                    System.out.println();
                }

            }
        }
    }
    public static void main(String[] args) throws Exception {
        CircularQueueA q = new CircularQueueA();
        q.display();
        q.add(5);
        q.add(6);
        q.add(7);
        q.add(8);
        q.display();   // 5 6 7 8
        q.remove();    //   6 7 8
        q.add(9);
        q.display();   //   6 7 8 9

        // 10 is print in Front but output will be normal like this // 6 7 8 9 10
        q.add(10);
        q.display();   // 10 6 7 8 9  -->  6 7 8 9 10

        // And for printing actual Circular Queue
        for (int i= 0; i<q.arr.length; i++){
            System.out.print(q.arr[i] + " ");
        }

//        q.add(11);    // This throws an exception

    }
}
