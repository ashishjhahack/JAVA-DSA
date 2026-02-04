package BinarySearch;

public class Problem1 {

    static int firstOcurrence(int[] arr, int target){
        int n = arr.length;
        int st = 0, end = n-1;

        int occurence = -1;
        while (st <= end){
            int mid = st + (end-st)/2;
            if (target == arr[mid]) {
                occurence = mid;
                end = mid - 1;   // Then go left side of the mid of array b/c checking the multiple occurence of the number
            }
            else if (target < arr[mid]){
                end = mid - 1;
            }
            else
                st = mid+1;    // go right side to the array
        }
        return occurence;
    }

    public static void main(String[] args) {
        int[] arr = {2, 5, 5, 5, 6, 6, 8, 9, 9, 9};
        int target = 5;
//        firstOcurrence(arr, target);
        System.out.println(firstOcurrence(arr, target));
    }
}
