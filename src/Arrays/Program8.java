package Arrays;

import java.util.Scanner;

public class Program8 {

    static int strictlyGreaterNumber(int[] arr, int x){
        int count = 0;
        for (int i = 0; i<arr.length; i++){
            if (arr[i] > x){
                count ++;
            }
        }
        return count;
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

        System.out.println("Enter x: ");
        int x = sc.nextInt();

        System.out.println("the no. which is greater tha x is "+ strictlyGreaterNumber(arr, x));
    }
}
