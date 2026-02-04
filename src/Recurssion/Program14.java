package Recurssion;

public class Program14 {

    static void FindAllIndices(int[] arr, int target , int idx){
        int n = arr.length;
        if (idx >= n){
            return;
        }

        // self work
        if (arr[idx] == target){
            System.out.print(idx + " ");    // b/c we have to print many index so we do not use return keyword
        }

        // recursive work


        FindAllIndices(arr, target, idx+1);

    }


    public static void main(String[] args) {
        int[] arr = {1, 2, 4, 6, 4, 4, 4};
        int target = 4;
        int n = arr.length;

        FindAllIndices(arr, target, 0);
    }
}
