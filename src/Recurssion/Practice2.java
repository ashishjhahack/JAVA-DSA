package Recurssion;

import java.util.Scanner;

public class Practice2 {

    static int PowerOfNumber(int p, int q){
        // base case
        if (q == 0){
            return 1;
        }

        return PowerOfNumber(p, q-1)*p;
    }

    static int SumofDigit(int n){
        // base case
        if (n >= 0 && n<=9) return n;

        int smallAns = SumofDigit(n/10);
        return smallAns + n%10;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the no. p: ");
        int p = sc.nextInt();
        System.out.println("Enter the no. q; ");
        int q = sc.nextInt();

//        int n= sc.nextInt();
//        System.out.println(SumofDigit(n));

        System.out.println(PowerOfNumber(p, q));


    }
}
