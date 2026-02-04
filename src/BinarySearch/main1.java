package BinarySearch;

public class  main1 {
    static boolean binarySearching(int[] a, int target){
        int n = a.length;          // T.C --> C1
        int st = 0,end = n-1;      //    "

        while (st <= end){
            int mid = (st+end)/2;      // T.C --> (logn)C2
            if (target == a[mid]){
                return true;   // value found
            }
            else if (target < a[mid]){
                end = mid-1;
            }
            else {
                st = mid+1;
            }
        }
        return false;      // value not found in the array         // T.C --> C3
    }
    public static void main(String[] args) {
        int[] a = {1, 2, 3, 4, 5};
        int target = 7;
//        while (target != 10){
//            System.out.printf("%d exists in arr: %b \n", target, binarySearching(a, target));
//            target++;
//        }

        System.out.println(binarySearching(a, target));
    }
}
