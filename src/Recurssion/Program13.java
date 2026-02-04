package Recurssion;

public class Program13 {

    // return index of target if target is present in an array   otherwise return -1
    static int FindIndex(int[] arr, int target , int idx){
        int n = arr.length;
        if (idx >= n){
            return -1;
        }

        // self work
        if (arr[idx] == target) return idx;

        // recursive work


        return FindIndex(arr, target, idx+1);

    }


    public static void main(String[] args) {
        int[] arr = {1, 2, 4, 6, 4};
        int target = 4;
        int n = arr.length;

        System.out.println(FindIndex(arr, target, 0));
    }
}
