package HashMap;

import java.sql.SQLOutput;
import java.util.HashMap;
import java.util.HashSet;

public class Problem3 {
    public static boolean isomorphicString(String s, String t){
//        if (s.length() != t.length()) return false;    // we don't have to write this
        HashMap<Character, Character> mp = new HashMap<>();
        for (int i = 0; i< s.length(); i++){
            Character sCh = s.charAt(i);    // Tell which character is present on that index
            Character tCh = t.charAt(i);
            if(mp.containsKey(sCh)){       // put sCh == key & tCh == value    // IT ensures that all character in t is mapped by only one character in t
                if (mp.get(sCh) != tCh)  return false;      // means indices
            }
            else if (mp.containsValue(tCh)) {  // It ensures that each character int t is mapped by only one character in s
                return false;            // means one character is not mapping to different character
            }
            else {      // Add a valid mapping when no conflicts are found
                mp.put(sCh, tCh);
            }
        }
        return true;
    }

    public static boolean Mtd2(String s, String t){
        HashMap<Character, Character> mp = new HashMap<>();
        HashSet<Character> hst = new HashSet<>();
        for (int i = 0; i<s.length(); i++){
            Character sCh = s.charAt(i);
            Character tCh = t.charAt(i);
            if (mp.containsKey(sCh)){
                if (mp.get(sCh) != tCh) return false;
            } else if (hst.add(tCh)) { // In this we can also use Hashset b/c set is uniquely identify
                return true;
            }else {
                mp.put(sCh, tCh);
                hst.add(tCh);
            }
        }
        return true;
    }
    public static void main(String[] args) {
        String s = "Ashish";
        String t = "Rohtoh";
        System.out.println(isomorphicString(s, t));

        System.out.println(Mtd2(s, t));
    }
}
