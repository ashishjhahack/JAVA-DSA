package Arrays;

import java.util.Scanner;

public class Program14 {

    static int findMax(int[] arr){
        int mx = Integer.MIN_VALUE;
        for (int i = 0; i<arr.length; i++){
            if (arr[i]>mx){
                mx = arr[i];
            }
        }
        return mx;
    }

    static int findSecondMax(int[] arr){
        int mx = findMax(arr);

        for (int i = 0; i<arr.length; i++){
            if (arr[i] == mx){
                arr[i] = Integer.MIN_VALUE;
            }
        }

        int findSecondMax = findMax(arr);
        return findSecondMax;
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

            System.out.println("find Second Max value: "+ findSecondMax(arr));
    }

}
