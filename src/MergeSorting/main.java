package MergeSorting;

public class main {

    static void displayArr(int[] arr){
        for (int val : arr){
            System.out.print(val + " ");
        }
    }
    static void merge(int[] arr, int l, int mid, int r){
        int n1 = mid-l+1;
        int n2 = r-mid;
        // create a temp arrays
        int[] left = new int[n1];
        int[] right = new int[n2];
        int i, j, k;
        // copy data to temp arrays
        for (i = 0; i < n1; i++) left[i] = arr[l+i];
        for (j = 0; j < n2; j++) right[j] = arr[mid+1+j];
        i = 0;
        j = 0;
        k = l;

        while (i<n1 && j<n2) {
            if (left[i] <= right[j]) {
                arr[k++] = left[i++];
            } else {
                arr[k++] = right[j++];
            }
        }

            // for stopping from out of bound and it is for remaining elements
            while (i<n1)
                arr[k++] = left[i++];

            while (j<n2)
                arr[k++] =right[j++];

    }
    static void mergeSort(int[] arr, int l, int r){
        // base case
        if (l >= r) return;

        int mid = (l+r)/2;
        mergeSort(arr, l, mid);
        mergeSort(arr, mid+1, r);
        merge(arr, l , mid, r);
    }

    public static void main(String[] args) {
        int[] arr = {41, 14, 34, 14, 2};
        int n = arr.length;

        System.out.println("Array before sorting: ");
        displayArr(arr);

        mergeSort(arr, 0, n-1);
        System.out.println("Array after sorting: ");
        displayArr(arr);
    }
}
