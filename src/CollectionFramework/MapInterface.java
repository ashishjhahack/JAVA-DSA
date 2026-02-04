package CollectionFramework;

import java.util.*;

public class MapInterface {
    public static void HashMapMtd(){
        HashMap<Integer, String> hmp = new HashMap<>();
        hmp.put(1, "Ashish");     // This is ordered a/c to number
        hmp.put(2, "Sqb");
        hmp.put(3, "trn");
        System.out.println(hmp);

        System.out.println(hmp.get(1));   // Ashish

        System.out.println(hmp.containsKey(2));
        System.out.println(hmp.containsValue("trn"));

//        hmp.put(1, "Ash");     // The last one is placed as a output
//        System.out.println(hmp);

        System.out.println(hmp.putIfAbsent(1, "ash"));
        System.out.println(hmp);
        System.out.println();

        System.out.println(hmp.entrySet());    // both key-value
        System.out.println(hmp.keySet());
        System.out.println(hmp.values());
        System.out.println();


        System.out.println("Iterate over keys:");
        for (Integer i : hmp.keySet()){
            System.out.print(i + " ");      // At place of integer and String you can also write var
        }
        System.out.println();
        System.out.println("Iterate over values;");
        for (String i : hmp.values()){
            System.out.print(i + " ");
        }
        System.out.println();
    }
    public static void main(String[] args) {
        HashMapMtd();
    }
}
