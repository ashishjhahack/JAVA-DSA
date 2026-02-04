package Arrays;

public class Practice3 {
    static void printArray(int[] arr){
        int n = arr.length;
        for (int i = 0; i<n; i++){
            System.out.print(arr[i]+",");
        }
    }
    static int[] reversingAnArray(int[] arr){
        int n = arr.length;
        int[] ans = new int[n];
        int j = 0;
        for (int i = n-1; i>=0; i--){
            ans[j++] = arr[i];
        }
        return ans;
    }
    static void swapinArray(int[] arr, int i , int j){
        int temp = arr[j];
        arr[j] = arr[i];
        arr[i] = temp;
    }
    static void reversingAnArrayMTD2(int[] arr){
        int n = arr.length;
        int i = 0, j = n-1;
        while (i<j){
            swapinArray(arr, i, j);
            i++;
            j--;
        }
    }

    public static void main(String[] args) {
        int[] arr = {1,3,46,8,9,5,23};
        int[] ans = reversingAnArray(arr);
        System.out.println("reversing an Array");
        printArray(ans);

        System.out.println();
        System.out.println("Second MTD of reversing an Array");
        reversingAnArrayMTD2(arr);
        printArray(arr);
    }
}
