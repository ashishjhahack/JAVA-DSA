package ArrayProblem;

import java.util.Scanner;

public class problem3 {
    static int[] freqArray(int[] arr){
        int n = arr.length;
        int[] freq = new int[1000005];

        for(int i = 0; i<n; i++){
            freq[arr[i]]++;
        }
        return freq;
    }
    public static void main(String[] args) {

        // Search the element in an array

        int[] arr = {5, 6, 5, 55, 4, 3434};
        Scanner sc = new Scanner(System.in);

        int[] freq = freqArray(arr);

        System.out.print("Enter the no. of queries:\n");
        int q = sc.nextInt();

        while (q>0){
            System.out.print("Enter the element you wanted to search:\n");
            int x = sc.nextInt();

            if(freq[x] > 0){
                System.out.println("yes");
            }
            else System.out.println("no");
            q--;
        }
    }
}
