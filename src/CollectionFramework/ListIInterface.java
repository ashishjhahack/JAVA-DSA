package CollectionFramework;

import java.util.*;

public class ListIInterface {
    public static void StackMtd(){
        Stack<String> st = new Stack<>();
        st.push("Ashish");
        st.push("Ronaldo");
        System.out.println(st.peek());
        System.out.println(st.pop());
        System.out.println(st.peek());

        System.out.println(st.size());
        System.out.println(st.empty());
    }
    public static void LinkedListMtd(){
        LinkedList<Integer> al = new LinkedList<>();
        al.add(4);
        al.add(5);
        al.add(6);
        System.out.println(al);

        System.out.println(al.get(1));     // 5
        al.set(1, 10);
        System.out.println(al);

        System.out.println(al.contains(10));    // true

        System.out.println(al.remove(2));
        System.out.println(al);

        System.out.println();

    }
    public static void ArrayListMtd(){
        ArrayList<Integer> al = new ArrayList<>();
        al.add(4);
        al.add(5);
        al.add(6);
        System.out.println(al);

        System.out.println(al.get(1));     // 5
        al.set(1, 10);
        System.out.println(al);

        System.out.println(al.contains(10));    // true
        System.out.println();
    }
    public static void main(String[] args) {
        ArrayListMtd();
        LinkedListMtd();
        StackMtd();
    }
}
