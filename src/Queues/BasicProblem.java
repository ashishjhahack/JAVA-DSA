package Queues;

import java.util.ArrayDeque;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

public class BasicProblem {
    public static void displayUsingArray(Queue<Integer> q){
        int n = q.size();
        int[] arr = new int[n];
        for (int i = n-1; i>= 0; i--){   // First remove the element from q
            q.remove(arr[i]);
        }
        for (int i = 0; i<n;i++){
//            System.out.print(arr[i]+ " ");
            q.add(arr[i]);
        }
        System.out.println("Display stack using Array "+ q);
    }
    public static void main(String[] args) {
        Queue<Integer> q = new ArrayDeque<>();
        q.add(1);
        q.add(2);
        q.add(3);
        q.add(4);
        q.add(5);
        System.out.println("The original Stack "+ q);
        Queue<Integer> u = new LinkedList<>();
        while (q.size()>0){
            u.add(q.remove());
        }
        System.out.println("The u Stack "+ u);
        System.out.println("The original Stack "+ q);

        while (u.size()>0){
            q.add(u.remove());
        }
        System.out.println("The original Stack "+ q);


        displayUsingArray(q);
    }
}
