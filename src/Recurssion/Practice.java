package Recurssion;

import java.util.Scanner;

public class Practice {

    static int ffibonacci(int n){
        if (n == 0 || n == 1) return n;

        int prev = ffibonacci(n-1);
        int prePrev = ffibonacci(n-2);

        return prev + prePrev;
    }

    static int factorial(int n){
        if (n == 0) return 1;

        return n * factorial(n-1);
    }

    static void printNumber(int n){
        // base case
        if (n == 1){
            System.out.println(1);
            return;
        }

        // recursive work
        printNumber(n-1);
        // self work
        System.out.println(n);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
//        printNumber(n);

//        for (int i = 1; i<n; i++){
//            System.out.println(factorial(i));
//        }
//        System.out.println(factorial(n));

        for (int i = 0; i<n; i++){
            System.out.println(ffibonacci(i));
        }


    }
}
