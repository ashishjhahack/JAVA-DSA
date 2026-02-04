package Arrays;

import java.util.Arrays;
import java.util.Scanner;

public class ArrayRefernce {

    static void printArray(int[] arr){
        for (int i = 0; i<arr.length; i++){
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        int arr[] = new int[5];

        // input
        arr[0] = 5;
        arr[1] = 6;
        arr[2] = 7;
        arr[3] = 8;
        arr[4] = 9;


        // output
        System.out.print("original array \n");
        printArray(arr);

        // trying to copy arr to arr_2
        // int[] arr_2 = arr;

        //  for copying this we us "clone"
//        int[] arr_2 = arr.clone();
//        int[] arr_2 = Arrays.copyOf(arr, 5);
        int[] arr_2 = Arrays.copyOfRange(arr, 0, 3);
        System.out.print("Copied array \n");

        printArray(arr_2 );

        // Changing some values of arr_2
        arr_2[0] = 0;
        arr_2[1] = 0;

        System.out.println("print array after changing arr_2 ");
        printArray(arr);

        System.out.println("copied arr_2 after changing arr_2 ");
        printArray(arr_2);
    }
}
