package Recurssion;

public class Program12 {

    static boolean FindArray(int[] arr, int target , int idx){
        int n = arr.length;
        if (idx >= n){
            return false;
        }

        // self work
        if (arr[idx] == target) return true;

        // recursive work

        return FindArray(arr, target, idx+1);

//        if (FindArray(arr, target, idx+1)){
//            return true;
//        }
//        else {
//            return false;
//        }
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 4, 6};
        int target = 4;

        if (FindArray(arr, target, 0)){
            System.out.println("Yes");
        }
        else {
            System.out.println("No");
        }
    }
}
