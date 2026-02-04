package Arrays;

import java.sql.SQLOutput;
import java.util.Scanner;

public class Practice {

    static void searchanElemnt(int[] arr, int target){
        int n = arr.length;
        for (int i=0; i<n; i++){
            if (arr[i] == target){
                System.out.println(i);
            }
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of an array:");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter the "+ n + " elements");
        for (int i = 0; i<n; i++){
            arr[i] = sc.nextInt();
        }

        System.out.println("Enter the element you searching:");
        int target = sc.nextInt();

        searchanElemnt(arr, target);
    }
}