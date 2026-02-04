package RadixSort;

public class main {

    static void displayArr(int[] arr){
        for (int val : arr){
            System.out.print(val + " ");
        }
        System.out.println();
    }
    static int findMax(int[] arr){
        int mx = Integer.MIN_VALUE;
        for (int i = 0; i<arr.length; i++){
            if (arr[i] > mx){
                mx = arr[i];
            }
        }
        return mx;
    }
    static void countSort(int[] arr, int place){
        int n = arr.length;
        int[] output = new int[n];
        int max = findMax(arr);        // find the target element of the array
        int[] count = new int[10];    // This is a frequency array     // and count is only form 0 to 9, So max is 10
        for (int i = 0; i<arr.length; i++){    // TC --> n
            count[(arr[i]/place)%10]++;         // This iterates ones, tens and hundreds line by line
        }
        // make prefix sum array of the count array
        for (int i = 1; i<count.length; i++){      // TC --> max (k)
            count[i] += count[i-1];
        }

        // Find the index of each element in the original array and put it in output array
        for (int i = n-1; i>=0; i--){      // TC --> n
            int idx = count[(arr[i]/place)%10] - 1;
            output[idx] = arr[i];
            count[(arr[i]/place)%10]--;
        }

        // copy all the element of output to the array
        for (int i = 0; i<n; i++){       // TC --> n
            arr[i] = output[i];
        }
    }

    static void RadixSorting(int[] arr){
        int max = findMax(arr);

        //apply counting sort elements based on place value
        for (int place = 1; max/place > 0; place *= 10){
            countSort(arr, place);
        }
    }

    public static void main(String[] args) {
        int[] arr = {43, 453, 626, 894, 0, 3};
        RadixSorting(arr);
        displayArr(arr);
    }
}
