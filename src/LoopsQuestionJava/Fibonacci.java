package LoopsQuestionJava;

import java.util.Scanner;

public class Fibonacci {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();

        int t1 = 0;
        int t2 = 1;
        int nextTerm = t1 + t2;

        System.out.print("fibbonacci series: " + t1 + ", "+ t2);

        for (int i = 3; i<=n; i++){
            System.out.print(", "+ nextTerm);
            t1 = t2;
            t2 = nextTerm;
            nextTerm = t1 + t2;
        }

    }
}
