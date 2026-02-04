package HashMap;

import java.util.*;

public class Problem1 {
    public static void main(String[] args) {
        int[] arr = {1, 3, 2, 1, 4, 1};
        HashMap<Integer, Integer> freq = new HashMap<>();
        for(int el: arr){
            if (!freq.containsKey(el)){     // If not any element then put the element with value 1
                freq.put(el, 1);
            }
            else{
                freq.put(el, freq.get(el) + 1);     // If get another same element then +1 the value
            }
        }
        System.out.println("Now the frequency map is ready");
        System.out.println(freq.entrySet());

        // for finding max in this
       int maxFreq = 0, anskey = -1;

//        for (var e: freq.entrySet()){
//            if(e.getValue()> maxFreq){
//                maxFreq = e.getValue();
//                anskey = e.getKey();
//            }
//        }

        // we also find this by traversing in key
        for (var key : freq.keySet()){
            if (freq.get(key) > maxFreq){
                maxFreq = freq.get(key);
                anskey = key;
            }
        }
        System.out.printf("%d has max freq and it occurs %d times", anskey, maxFreq);
    }
}
