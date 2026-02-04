package HashSet;

import java.util.*;

public class Basics {
    public static void main(String[] args) {
        HashSet<String> st = new HashSet<>();
        st.add("Ash");
        st.add("Sqb");
        st.add("trn");
        st.add("Rahul");
        st.add("Sqb");
        System.out.println(st);

        st.remove("Sqb");
        System.out.println(st.contains("Sqb"));

        System.out.println(st);

        for (String s : st){
            System.out.println(s);
        }
    }
}
