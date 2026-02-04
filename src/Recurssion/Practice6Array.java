package Recurssion;

import java.util.Scanner;

public class Practice6Array {

    static boolean FindingArray(int[] arr, int target, int idx){
        int n = arr.length;
        if (idx == n) return false;

        if (arr[idx] == target) return true;

       return FindingArray(arr, target, idx+1);


    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the n: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        for (int i = 0; i<n; i++){
            arr[i] = sc.nextInt();
        }

        System.out.println("Enter the x; ");
        int target = sc.nextInt();

        if (FindingArray(arr, target, 0)){
            System.out.println("yes");
        }
        else {
            System.out.println("No");
        }

    }
}
