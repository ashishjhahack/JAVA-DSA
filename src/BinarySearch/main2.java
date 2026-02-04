package BinarySearch;

public class main2 {
    static boolean recursiveBS(int[] a, int st, int end, int target){
        if (st>end) return false;   // basecase    // you can return this in last position too
        int mid = st + (end - st)/2;
        if (target == a[mid]){
            return true;
        }
        else if (target < a[mid]){
            return recursiveBS(a, st, mid-1, target);    // subproblem
        }
        else {
            return recursiveBS(a, mid+1, end, target);    // subproblem
        }
    }
    public static void main(String[] args) {
        int[] a = {1, 2, 3, 4, 5};
        int target = 0;
        while (target != 10){
            System.out.printf("%d exists in arr: %b \n", target, recursiveBS(a, 0, a.length-1, target));
            System.out.println();
            target++;
        }
    }
}
