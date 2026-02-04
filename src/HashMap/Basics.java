package HashMap;

import java.util.HashMap;
import java.util.Map;

public class Basics {
    public static void basicProblem(){
        HashMap<String, Integer> hmp = new HashMap<>();
        hmp.put("Akash", 21);
        hmp.put("Yash", 16);
        hmp.put("Rishika", 19);
        hmp.put("Harry", 18);
//        for (Map.Entry<String, Integer> e: hmp.entrySet()){
//            System.out.printf("The age of %s is %d\n", e.getKey(), e.getValue());
//        }
//        System.out.println();


        // Easy mtd
        for (var e: hmp.entrySet()){
            System.out.printf("The age of %s is %d\n", e.getKey(), e.getValue());
        }
        System.out.println();
        System.out.println("key :");
        for(String k: hmp.keySet()){
            System.out.print(k+" ");
            System.out.print(hmp.get(k)+ " ");        // It prints the value
        }
    }
    public static void main(String[] args) {
        basicProblem();
    }
}
