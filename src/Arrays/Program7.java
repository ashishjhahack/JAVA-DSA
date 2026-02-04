package Arrays;

import java.util.Scanner;

public class Program7 {

    static int lastOccurences(int[] arr, int x){
        int lastIndex = -1;
        for (int i= 0; i<arr.length; i++){
            if (arr[i] == x){
                lastIndex = i;
            }
        }
        return lastIndex;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of an Array: ");
        int n = sc.nextInt();

        int[] arr = new int[n];
        System.out.println("Enter the "+ n + " elements");

        for (int i = 0; i< arr.length; i++){
            arr[i] = sc.nextInt();
        }

        System.out.println("Enter x: ");
        int x = sc.nextInt();

        System.out.println("Last occurences of x: "+ lastOccurences(arr, x));
    }
}
