package Recurssion;

import java.util.Scanner;

public class  Program7 {

    //This is main Question
    static int SumOfNN(int n){
        if (n == 0)  return n;

        if (n%2 == 0){
            return SumOfNN(n-1)-n;
        }else {
            return SumOfNN(n-1)+n;
        }
    }

    // This is a example in which only add the n
//    static int SumOfNN1(int n){
//        if (n == 0){
//            return n;
//        }
//
//        return SumOfNN1(n-1) + n;
//    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        System.out.println(SumOfNN(n));
    }
}
