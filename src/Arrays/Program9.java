package Arrays;

import java.util.Scanner;

public class Program9 {

    static boolean isSorted(int[] arr){
        boolean check = true;

        for (int i = 1; i<arr.length; i++){
            /*
            if we let i = 0
            arr[0] < arr[-1]     // So this is not possible
             */
            if (arr[i] < arr[i-1]){
                // not sorted
                check = false;
                break;
            }
        }
        return check;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of array");
        int n = sc.nextInt();

        int[] arr = new int[n];
        System.out.println("Enter the "+ n  +" elements");

        for (int i = 0; i< arr.length; i++){
            arr[i] = sc.nextInt();
        }

        System.out.println("is sorted " + isSorted(arr));

    }
}
