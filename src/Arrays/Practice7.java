package Arrays;

public class Practice7 {
    static void printArray(int[] arr){
        int n = arr.length;
        for (int i = 0; i<n; i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }
    static void swapArray(int[] arr, int i, int j){
        int temp = arr[j];
        arr[j] = arr[i];
        arr[i] = arr[j];
    }
    static void SortingZeroesAndOnes(int[] arr){
        int n = arr.length;
        int left = 0, right = n-1;
        while (left < right){
            if (arr[left] == 1 && arr[right] == 0){
                swapArray(arr, left, right);
                left++;
                right--;
            }
            if (arr[left] == 0){
                left++;
            }
            if (arr[right] == 1){
                right--;
            }
        }
    }
    public static void main(String[] args) {
        int[] arr = {0, 0, 1, 1, 1, 1, 0, 1, 0};
        int n = arr.length;
        System.out.println("Original Array");
        printArray(arr);

        SortingZeroesAndOnes(arr);
        System.out.println("Sorted array");
        printArray(arr);
    }
}
