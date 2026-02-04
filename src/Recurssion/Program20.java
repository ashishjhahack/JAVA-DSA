package Recurssion;

public class Program20 {

    static void SubsteSum(int[] arr, int idx, int sum){
        int n = arr.length;

        if (idx >= n){
            System.out.print(sum + " ");
            return;
        }

        // curr idx + sum
        SubsteSum(arr, idx+1, sum + arr[idx]);   // include the element

        // curr ans
        SubsteSum(arr, idx+1, sum);    // exclude the element
    }

    public static void main(String[] args) {
        int[] arr = {2, 4, 5};

        SubsteSum(arr, 0, 0);
    }
}
