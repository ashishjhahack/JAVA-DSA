package LoopsQuestionJava;

import java.util.Scanner;

public class SumOFnNaturalnumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int count = 0;
        for (int i = 0; i<= n; i++){
            count += i;
        }
        System.out.println(count);
        }

}
