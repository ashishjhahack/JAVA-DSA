package Recurssion;

import java.util.Scanner;

public class Practice4 {

    static int SumOfAlternateSignNumber(int n){
        if (n == 0){
            return n;
        }

        if (n%2 == 0){
            return SumOfAlternateSignNumber(n-1) - n;
        }
        else {
            return SumOfAlternateSignNumber(n-1) + n;
        }

//        return SumOfAlternateSignNumber(n/10) + n%10;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        System.out.println(SumOfAlternateSignNumber(n));
    }
}
