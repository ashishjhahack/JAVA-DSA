package Arrays;

import java.util.Scanner;

public class Program17 {

    static int[] RotateArray(int[] arr, int k){
        int n = arr.length;
        k = k % n;
        int[] ans = new int[n];
        int j = 0;

        for (int i = n-k; i<n; i++){
            ans[j++] = arr[i];
        }
        for (int i = 0; i < n-k; i++){
            ans[j++] = arr[i];
        }
        return ans;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the array: ");
        int n = sc.nextInt();
        int[] arr = new int[n];

        System.out.println("Enter the "+ n + " elements: ");
        for (int i = 0; i<n; i++){
            arr[i] = sc.nextInt();
        }

        System.out.println("Enter the k: ");
        int k = sc.nextInt();

        System.out.println("Original Array: ");
        for (int i = 0; i<n; i++){
            System.out.print(arr[i] + " ");
        }
        System.out.println();

        int[] ans = RotateArray(arr, k);
        System.out.println("After rotation: ");
        for (int i = 0; i<n; i++){
            System.out.print(ans[i] + " ");
        }
        System.out.println();

    }
}
