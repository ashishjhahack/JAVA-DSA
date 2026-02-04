package Arrays;

import java.util.Scanner;

public class Program22 {

    static void printArray(int[] arr){
        for (int i = 0; i<arr.length; i++){
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }
    static void swapInArray(int[] arr, int i, int j ){
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
    static void reverse(int[] arr){
        int i =0, j = arr.length-1;
        while (i<j){
            swapInArray(arr, i, j);
            i++;
            j--;
        }
    }

    static int[] sortSquare(int[] arr){
        int n = arr.length;
        int left = 0, right = n-1;
        int[] ans = new int[n];
        int k = 0;

        while (left <= right){
            if (Math.abs(arr[left]) > Math.abs(arr[right])){
                ans[k++] = arr[left] * arr[left];            // we also right this as [k++]
//                k++;
                left++;
            }
            else {
                ans[k++] = arr[right] * ans[right];
                right--;
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the array: ");
        int n = sc.nextInt();
        int[] arr = new int[n];

        System.out.println("Enter the " + n + " elements: ");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.println("Original Array: ");
        printArray(arr);

        int[] ans = sortSquare(arr);
        System.out.println("Sorted Array: ");
        reverse(ans);
        printArray(ans);
    }

}
