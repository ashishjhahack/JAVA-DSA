package ArrayProblem;

import java.util.*;

public class problem1 {
    static int secondLargestElement(int[] arr){
        int n = arr.length;
        Arrays.sort(arr);
        int ans = 0;
        for(int i = 0; i<n-1; i++){
            ans = arr[i];
        }
        return ans;
    }
    static int uniqueNumber(int[] arr){
        int n = arr.length;
        int ans = 0;
        for (int i = 0; i<n; i++){
            for(int j = i+1; j<n; j++){
                if (arr[i] == arr[j]){
                    arr[i] = -1;
                    arr[j] = -1;
                }
            }
        }
        for(int i = 0; i<n; i++){
            if(arr[i] > 0){
                ans = arr[i];
                 break;
            }
        }
        return ans;
    }
    static void lastOccurrence(int[] arr, int x){
        int n = arr.length;
        int lastIndex = 0;
        for(int i = 0; i<n; i++){
            if(arr[i] == x) lastIndex = i;
        }
        System.out.println(lastIndex);
    }
    public static void main(String[] args) {
        int[] arr = {2, 3, 5, 6, 4, 5, 8, 5, 5, 9, 10, 5, 2, 3};
        System.out.print("Enter the target \n");
        Scanner sc = new Scanner(System.in);
        int x = sc.nextInt();

        lastOccurrence(arr, x);

        System.out.println("The unique no. is " + uniqueNumber(arr));

        System.out.println(secondLargestElement(arr));
    }
}
