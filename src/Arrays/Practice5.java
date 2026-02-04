package Arrays;

public class Practice5 {
    static int[] rotateAnArray(int[] arr, int k){
        int n = arr.length;
        k = k%n;
        int[] ans = new int[n];
        int j = 0;
        for (int i = n-k; i<n; i++){
            ans[j++] = arr[i];
        }
        for (int i = 0; i<n-k; i++){
            ans[j++] = arr[i];
        }
        return ans;
    }

    // Method 2 for rotating an Array
    static void swapinArray(int[] arr, int i, int j){
        int temp = arr[j];
        arr[j] = arr[i];
        arr[i] = temp;
    }
    static void reverseAnArray(int[] arr, int i, int j){
        while (i<j){
            swapinArray(arr, i, j);
            i++;
            j--;
        }
    }
    static void rotatingAnArrayMTD2(int[] arr, int k){
        int n = arr.length;
        k = k%n;
        reverseAnArray(arr,0, n-k-1);
        reverseAnArray(arr, n-k, n-1);
        reverseAnArray(arr, 0, n-1);
    }
    static void printArray(int[] arr){
        int n = arr.length;
        for (int i =0; i<n; i++){
            System.out.print(arr[i]+ " ");
        }
    }
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5};
        int n = arr.length;
        int k = 4;

        System.out.println("Original Array");
        printArray(arr);
        System.out.println();

        int[] ans = rotateAnArray(arr, k);
        System.out.println("Rotate Array");
        for (int i = 0; i<n; i++){
            System.out.print(ans[i]+ " ");
        }

        System.out.println();
        System.out.println();

        rotatingAnArrayMTD2(arr, k);
        System.out.println("MTD-2 for rotating an Array");
        printArray(arr);
    }
}
