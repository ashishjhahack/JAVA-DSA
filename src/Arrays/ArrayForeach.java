package Arrays;

import java.util.Scanner;

public class ArrayForeach {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = new int[5];
        arr[0] = 41;
        arr[1] = 42;
        arr[2] = 46;
        arr[3] = 49;
        arr[4] = 48;
        System.out.println(arr[3]);

        // Input using for loop
        for (int i = 0; i<arr.length; i++){
            arr[i] = sc.nextInt();
        }

//        // Output using for loop
//        for (int i = 0; i<arr.length; i++){
//            System.out.print(arr[i]);
//        }

        // For-each loop
        for (int num : arr){  // Here the num represents Element of an Array
            System.out.print(num + " ");   // for every Element in an Array print the Element
        }

    }
}
