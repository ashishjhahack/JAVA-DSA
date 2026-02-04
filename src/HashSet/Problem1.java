package HashSet;

import java.util.HashSet;

public class Problem1 {
    public static int longestConsecutiveElements(int[] arr){
        HashSet<Integer> st = new HashSet<>();
        for (int el : arr) st.add(el);   // Store the array element in Set

        int maxStreak = 0;
        for (int num : st){
            if (!st.contains(num-1)){   // means num is starting point of sequence
                int currNum = num;      // 1
                int currLength = 1;
                while (st.contains(currNum+1)){
                    currLength++;
                    currNum++;
                }
                maxStreak = Math.max(maxStreak, currLength);
            }
        }
        return maxStreak;
    }
    public static void main(String[] args) {
        int[] arr = {100, 4, 200, 1, 3, 2};
        System.out.println(longestConsecutiveElements(arr));
    }
}
