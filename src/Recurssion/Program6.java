package Recurssion;

import java.util.Scanner;

public class Program6 {

    static void MultiOfNum(int num, int k){

        if (k==1){
            System.out.println(num);
            return;
        }

        MultiOfNum(num, k-1);
        System.out.println(num * k);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the num: \n");
        int num = sc.nextInt();
        System.out.println("Enter the k: \n");
        int k = sc.nextInt();
        MultiOfNum(num, k);
    }
}
