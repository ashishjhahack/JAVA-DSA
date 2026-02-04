package CollectionFramework;

import java.util.HashSet;
import java.util.LinkedHashSet;

public class SetInterface {
    public static void LinkedHashsetMtd(){
        LinkedHashSet<Integer> Lhst = new LinkedHashSet<>();
        Lhst.add(1);
        Lhst.add(2);
        Lhst.add(3);
        Lhst.add(44);
        Lhst.add(23);
        Lhst.add(46);
        Lhst.add(36);
        System.out.println(Lhst);
    }
    public static void HashSetMtd(){
        HashSet<Integer> hst = new HashSet<>();
        hst.add(1);
        hst.add(2);
        hst.add(3);
        System.out.println(hst);   // 1 2 3

        hst.add(1);
        hst.add(1);
        hst.add(3);
        System.out.println(hst);   // 1 2 3    b/c of his uniqueness

        hst.remove(2);
        System.out.println(hst.contains(2));    // false
        System.out.println(hst.size());

        hst.add(45);
        hst.add(34);
        hst.add(6);
        hst.add(44);
        System.out.println(hst);      // we can clearly see the output is unordered
    }
    public static void main(String[] args) {
        HashSetMtd();
        LinkedHashsetMtd();
    }
}
