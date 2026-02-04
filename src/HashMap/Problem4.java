package HashMap;

import java.util.*;

public class Problem4 {
    public static int[] twoSum(int[] arr, int target){
        int n = arr.length;
        int[] ans = {-1, -1};
        for (int i = 0; i<n; i++){
           for (int j = i+1; j<n; j++) {
               if (arr[j] == target - arr[i]) {
                   ans = new int[]{i, j};
                   return ans;
               }
           }
        }
        return ans;
    }

    public static int[] twoSumMtd2(int[] arr, int target) {
        int n = arr.length;
        int[] ans = {-1};
        // value, index
        HashMap<Integer, Integer> mp = new HashMap<>();
        for (int i = 0; i < n; i++) {
            int partner = target - arr[i];
            if (mp.containsKey(partner)) {
                ans = new int[]{i, mp.get(partner)};
                return ans; // Return the result immediately once a match is found
            }
            mp.put(arr[i], i);
        }
        return ans;
    }

    public static void main(String[] args) {
        int[] arr = {1, 5, 7, 4};
        int target = 11;
        System.out.println(Arrays.toString(twoSum(arr, target)));
        System.out.println(Arrays.toString(twoSumMtd2(arr, target)));
    }
}
