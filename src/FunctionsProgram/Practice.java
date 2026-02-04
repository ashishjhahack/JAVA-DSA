package FunctionsProgram;

import java.util.Scanner;

public class Practice {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = new int[5];

        // Input
        for (int i = 0; i<arr.length; i++){
            arr[i] = sc.nextInt();
        }


        //Output :- for output you directly use toString mtd
//        System.out.println(Arrays.toString(arr));
    }
}