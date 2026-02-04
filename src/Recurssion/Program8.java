package Recurssion;

import java.util.Scanner;

public class Program8 {

    //This is a Recursion/algorithm method
    static int GCD(int x, int y){
        if (y == 0){
            return x;
        }
        return GCD(y, x%y);

    }

    // This is a normal iteration mtd
//    static int iGCD(int x, int y){
//        while (x % y != 0){
//            int rem = x%y;
//            x = y;
//            y = rem;
//        }
//        return y;
//    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int x = sc.nextInt();
        int y = sc.nextInt();

        System.out.println(GCD(x, y));
    }
}
