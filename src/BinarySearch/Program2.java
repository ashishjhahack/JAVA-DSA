package BinarySearch;

import java.util.Scanner;

public class Program2 {
    static int binarySearchMtd(int n){
        int st = 0, end = n;
        int ans = -1;
        while (st <= end){
            int mid = st + (end-st)/2;
            int val = mid*mid;
            if (val == n){
                return mid;
            } else if (val < n) {
                ans = mid;
                st = mid+1;
            }else {
                end = mid-1;
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        // Linear search :  T.C --> (n)^1/2
//        int i = 0;
//        while (i*i <= n){
//            i++;
//            if (i*i > n){
//                break;
//            }
//        }
//        System.out.println(i-1);

        System.out.println(binarySearchMtd(n));
    }
}
