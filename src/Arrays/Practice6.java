package Arrays;

import java.util.Scanner;

public class Practice6 {
    static int[] freqArray(int[] arr){
        int[] freq = new int[100005];

        for (int i = 0; i<arr.length; i++){
            freq[arr[i]]++;
        }
        return freq;
    }
    public static void main(String[] args) {
        int[] arr = {5, 7, 8, 7, 45, 4, 7};
        int n = arr.length;
        Scanner sc = new Scanner(System.in);

        int[] freq = freqArray(arr);

        int q = 4;
        System.out.println("Enter the number to be searched");
        while (q>0){
            int x = sc.nextInt();
            if (freq[x] > 0){
                System.out.println("Yes");
            }
            else {
                System.out.println("No");
            }
            q--;
        }
    }
}
