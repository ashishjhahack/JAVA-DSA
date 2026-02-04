package HashMap;

import java.util.HashMap;

public class Problem5 {
    public static int zeroSumLargestSubArray(int[] arr){
        HashMap<Integer, Integer> mp = new HashMap<>();
        int maxLen = 0, prefixSum = 0;
        mp.put(0, -1);
//        prefixSum, index
        for (int i = 0; i<arr.length; i++){
            prefixSum += arr[i];
            if (mp.containsKey(prefixSum)){
                maxLen = Math.max(maxLen, i-mp.get(prefixSum));
            }else {
                mp.put(prefixSum, i);
            }
        }
        return maxLen;
    }
    public static void main(String[] args) {
        int[] arr = {15, -2, 2, -8, 1, 7, 10,};
        System.out.println(zeroSumLargestSubArray(arr));
    }
}
