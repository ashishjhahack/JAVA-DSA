package Recurssion;

public class Program9Array {

    static void printArray(int[] arr, int idx){
        // base case
        if (idx == arr.length){
            return;
        }

        // self work
        System.out.print(arr[idx]);

        // recursive work
        printArray(arr, idx+1);
    }

    public static void main(String[] args) {
        int[] arr = {5, 6, 7, 8, 9};
        printArray(arr, 0);
    }
}
