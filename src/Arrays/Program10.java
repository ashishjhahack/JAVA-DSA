package Arrays;

//import java.util.Arrays;
import java.util.*;

public class Program10 {

    static int[] smallestAndLargestElement(int[] arr){
        Arrays.sort(arr);
        int[] ans = {arr[0], arr[arr.length - 1]};
        return ans;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of array");
        int n = sc.nextInt();

        int[] arr = new int[n];
        System.out.println("Enter the "+ n  +" elements");

        for (int i = 0; i< arr.length; i++){
            arr[i] = sc.nextInt();
        }

        int[] ans = smallestAndLargestElement(arr);
        System.out.println("smallest: " + ans[0]);
        System.out.println("largest: " + ans[1]);
    }
}
