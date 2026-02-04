package LinkedList;

public class basics {
    public static void displayRecursively(Node head){
        if (head == null) return;
        System.out.print(head.data + " ");
        displayRecursively(head.next);
    }
    public static void display(Node head){
        //  // displaying the element using loop

        Node temp = head;
        for (int i = 0; i<=4; i++){
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
        System.out.println();


        // if we don't know the size of the Linked List then while loop is a better way
//        Node temp2 = head;
//        while (temp2 != null){
//            System.out.print(temp2.data + " ");
//            temp2 = temp2.next;
//        }
    }
    public static class Node{
        int data;  // value
        Node next;   // address of the next Node

        // Constructor
        Node(int data){
            this.data = data;
        }
    }
    public static void main(String[] args) {
//        Node x = new Node();
//        System.out.println(x.next);     // print: null
//        System.out.println(x.data);     // print: 0

        Node a = new Node(5);
        System.out.println(a.next);   // null
        Node b = new Node(3);
        Node c = new Node(9);
        Node d = new Node(8);
        Node e = new Node(16);

        // 5 3 9 8 16
        a.next = b;   // 5 --> 3 9 8 16      By this we linked 5 and 3

        System.out.println(a.data);
        System.out.println(a.next.data);

        System.out.println(a.next);   // LinkedList.basics$Node@5f184fc6
        System.out.println(b);        // same   "

        System.out.println(c);
        System.out.println(a);

        // Now linked the all elements
        b.next = c;
        c.next = d;
        d.next = e;      // 5 --> 3 --> 9 --> 8 --> 16
        // After making this we only need [a] to access all this element
        System.out.println(a.next.next.data);

        // display:- using loop
        display(a);

        // display:- using recursion
        displayRecursively(a);
    }
}
