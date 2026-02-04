package Arrays;

public class Practice2 {
    static void SumofArray(int[] arr){
        int sum = 0;
        for (int i = 0; i<arr.length; i++){
            sum = sum+arr[i];
        }
        System.out.println(sum);
        }
    static void maxValOfArray(int[] arr){
        int max = Integer.MIN_VALUE;
        for (int i = 0; i< arr.length; i++){
            if (max<arr[i]){
                max = arr[i];
            }
        }
        System.out.println(max);
    }

    static void findMinValOfArray(int[] arr){
        int min = Integer.MAX_VALUE;
        for (int i = 0; i<arr.length; i++){
            if (min > arr[i]){
                min = arr[i];
            }
        }
        System.out.println(min);
    }

    static void countOccurence(int[] arr, int target){
        int count = 0;
        for (int i = 0; i<arr.length; i++){
            if (arr[i] == target){
                count++;
            }
        }
        System.out.println(count);
    }

    static void firstAndLastIdx(int[] arr, int target){
        int firstidx = 0;
        for (int i = 0; i<arr.length; i++){
            if (arr[i] == target){
                firstidx = i;
                break;
            }
        }
        int lastidx = 0;
        for (int i = 0; i< arr.length; i++){
            if (arr[i] == target){
                lastidx = i;
            }
        }
        System.out.println(firstidx);
        System.out.println(lastidx);
    }
    static void pairsInArray(int[] arr, int target){
        int count = 0;
        for (int i = 0; i<arr.length; i++){
            for (int j = i+1; j<arr.length; j++){
                if (arr[i] + arr[j] == target){
                    count++;
                }
            }
        }
        System.out.println(count);
    }
    static void findUniqueNumber(int[] arr){    // This question is in doubt
        int count = 1;
        int i;
        int j;
        for (i = 0; i<arr.length; i++){
            for (j = i+1; j<arr.length; j++){
                if (arr[i] == arr[j] && i != j){
                    break;
                }
            }
            if (j == arr.length){
                System.out.print(arr[i]+ ", ");
                ++count;
            }
        }
    }


    public static void main(String[] args) {
        int[] arr = {2,3,4,4,4,5,4,6,7,2,1};
        int target = 4;
        System.out.println("The sum of the elements in Array is");
        SumofArray(arr);

        System.out.println("the maximum element in the array is");
        maxValOfArray(arr);

        System.out.println("The minimum value in the array is");
        findMinValOfArray(arr);

        System.out.println("The counting of target elements in the array is");
        countOccurence(arr, target);

        System.out.println("The first and last index of the array is");
        firstAndLastIdx(arr, target);

        System.out.println("Count the pair in array whose sum is equal to the target element");
        pairsInArray(arr, target);

        System.out.println("Find the unique numbers in array");
        findUniqueNumber(arr);
    }
}
