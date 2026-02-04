package CountSort;

public class  Main {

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
    static void basicCount(int[] arr){
        int max = findMax(arr);        // find the target element of the array
        int[] count = new int[max+1];    // This is a frequency array
        for (int i = 0; i<arr.length; i++){
            count[arr[i]]++;
        }
        int k = 0;
        // 0 2 0 3 1 2
        for (int i = 0; i< count.length; i++){    // This loop for traversing in count
            for (int j = 0; j<count[i]; j++){     // This is to put the element into array in sorted order
                arr[k++] = i;
            }
        }
    }

    // mtd-2 :- for maintaining stability
    static void countSort(int[] arr){
        int n = arr.length;
        int[] output = new int[n];
        int max = findMax(arr);        // find the target element of the array
        int[] count = new int[max+1];    // This is a frequency array
        for (int i = 0; i<arr.length; i++){    // TC --> n
            count[arr[i]]++;
        }
        // make prefix sum array of the count array
        for (int i = 1; i<count.length; i++){      // TC --> max (k)
            count[i] += count[i-1];
        }

        // Find the index of each element in the original array and put it in output array
        for (int i = n-1; i>=0; i--){      // TC --> n
            int idx = count[arr[i]] - 1;
            output[idx] = arr[i];
            count[arr[i]]--;
        }

        // copy all the element of output to the array
        for (int i = 0; i<n; i++){       // TC --> n
            arr[i] = output[i];
        }
    }

    public static void main(String[] args) {
        int[] arr = {1, 4, 5, 2, 2, 5};
//        basicCount(arr);
        countSort(arr);
        displayArr(arr);
    }
}
