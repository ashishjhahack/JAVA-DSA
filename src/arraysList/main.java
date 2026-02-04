package arraysList;

import java.util.ArrayList;

public class main {

    public static void main(String[] args) {

        //Wrapper class
        Integer in = Integer.valueOf(4);
        System.out.println(in);

        Float f = Float.valueOf(4.5f);
        System.out.println(f);

        // Syntax
        ArrayList<Integer> li = new ArrayList<>();

        // for adding new element
        li.add(5);
        li.add(6);
        li.add(7);
        li.add(8);

        // get an element at index i
        System.out.println(li.get(0));  // Output:- 5

        // Print with for loop
        for (int i = 0; i< li.size(); i++){
            System.out.print(li.get(i)+" ");
        }
        System.out.println();

        // Print array list directly
        System.out.println(li);

        // adding element at some index 1
        li.add(1,234);
        System.out.println(li);

        // modifying element at index i
        li.set(1,10);
        System.out.println(li);

        // removing an Element at index i
        li.remove(1);
        System.out.println(li);

        // removing an Element e
        li.remove(Integer.valueOf(8));
        System.out.println(li.remove(Integer.valueOf(8)));   //this show boolean value
        System.out.println(li);

        // Checking if an element exists
        boolean ans = li.contains(Integer.valueOf(6));
        System.out.println(ans);


        // If you don't specify class, you can put anything inside l
        ArrayList l = new ArrayList();
        l.add("ashish");
        l.add(1);
        l.add(true);
        System.out.println(l);
    }
}
