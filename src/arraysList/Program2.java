package arraysList;

import java.util.ArrayList;
import java.util.Collections;

public class Program2 {

    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        list.add(0);
        list.add(10);
        list.add(3);
        list.add(5);
        list.add(22);
        list.add(10);
        System.out.println(list);

        Collections.sort(list);
        System.out.println("Ascending Order: " + list);

        Collections.sort(list, Collections.reverseOrder());
        System.out.println("Descending order: "+ list);



        // Now we have to do fora a Strings
        ArrayList<String> li = new ArrayList<>();
        li.add("Welcome");
        li.add("To");
        li.add("The");
        li.add("DSEU");
        li.add("College");
        System.out.println(li);

        Collections.sort(li);
        System.out.println(li);

        Collections.sort(li, Collections.reverseOrder());
        System.out.println(li);
    }
}
