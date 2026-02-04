package Recurssion;

public class Practice5Array {

    static int sumInArray(int[] arr, int idx){
        if (idx == arr.length) return 0;

        int smallAns = sumInArray(arr, idx+1) + arr[idx];
        return smallAns;
    }
    static int maxInArray(int[] arr, int idx){
        if (idx == arr.length) return 0;

        int snallAns = maxInArray(arr, idx+1);

        return Math.max(arr[idx], snallAns);
    }
    static void printArray(int[] arr, int idx){
        if (idx == arr.length){
            return;
        }
        System.out.print(arr[idx]);

        printArray(arr, idx+1);
    }

    public static void main(String[] args) {
        int[] arr = {5, 4, 2, 3};

//        printArray(arr, 0);

        System.out.println(maxInArray(arr, 0));

        System.out.println(sumInArray(arr, 0));
    }
}
