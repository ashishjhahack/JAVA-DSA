package Recurssion;

public class Program11 {

    static int sumOfArray(int[] arr, int idx){
        // base case
        if (idx == arr.length){
            return 0;
        }

        // sub problem
        int smallAns = sumOfArray(arr, idx+1);

        // self work
        return smallAns + arr[idx];
    }

    public static void main(String[] args) {
        int[] arr = {2, 3, 5, 20, 1};
        System.out.println(sumOfArray(arr, 0));
    }
}
