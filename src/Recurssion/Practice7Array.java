package Recurssion;

public class Practice7Array {

    static void FindAllIndices(int[] arr, int target, int idx){
        int n = arr.length;
        if (idx == n) return;

        if (arr[idx] == target){
            System.out.print(idx + " ");
        }

        FindAllIndices(arr, target, idx+1);
    }

    public static void main(String[] args) {
        int[] arr = {1,2,3,2,2,5};
        int target = 2;

        FindAllIndices(arr, target, 0);
    }
}
