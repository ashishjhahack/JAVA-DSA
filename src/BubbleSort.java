public class BubbleSort {

    static void bubbleSort(int[] a){
        int n = a.length;

        // n-1 iteration/passes
        for (int i = 0; i < n-1; i++){

            boolean flag = false;     // has any swapping happened

            for (int j = 0; j < n-i-1; j++){
                /*
                last i elements are already at correct sorted positions, so no need to check them
                 */
                if (a[j] > a[j+1]) {
                    // swap - a[j] , a[j+1]
                    int temp = a[j];
                    a[j] = a[j + 1];
                    a[j + 1] = temp;
                    flag = true;    // when some swap has happen then this become true
                }
            }
        }
    }

    public static void main(String[] args) {
        int[] a = {7, 6, 5, 4, 3};
        bubbleSort(a);
        for (int i : a){
            System.out.print(i + " ");
        }
    }
}
