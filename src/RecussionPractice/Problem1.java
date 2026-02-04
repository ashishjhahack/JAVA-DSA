package RecussionPractice;

import java.util.Scanner;

public class Problem1 {

    static int sumOfDigit(int n){
        if(n>=0 && n<=9){
            return n;
        }
        return sumOfDigit(n/10) + n%10;
    }
    static int fibonacci(int n){
        if(n==0 || n==1) return n;
        return fibonacci(n-1) + fibonacci(n-2);
    }
    static int factorial(int n){
        if(n == 0){
            return 1;
        }
        return n* factorial(n-1);
    }
    static void printNaturalNumber(int n){
        if (n==1){
            System.out.print(1);
            return;
        }
        printNaturalNumber(n-1);
        System.out.print(" "+n);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        printNaturalNumber(n);
        System.out.println();

        System.out.println(factorial(n));

        for (int i = 0; i<=n; i++){
            System.out.print(fibonacci(i) + " ");
        }
        System.out.println();

        System.out.println(sumOfDigit(n));
    }
}

