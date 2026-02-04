package LinkedList.DoublyLL;

public class Basics {
    public static class Node{
        int val;
        Node next;
        Node prev;
        Node(int val){
            this.val = val;
        }
    }
    public static void displayAll(Node head){
        Node temp = head;
        while (temp != null){
            System.out.print(temp.val + " ");
            temp = temp.next;
        }
        System.out.println();
    }
    public static void displayRev(Node tail){
        Node temp = tail;
        while (temp != null){
            System.out.print(temp.val + " ");
            temp = temp.prev;
        }
        System.out.println();
    }
    public static void displayByTail(Node random){
        Node temp = random;
        while (temp.prev != null){
            temp = temp.prev;            // Now temp is at head. So print the list
        }
        while (temp != null){
            System.out.print(temp.val + " ");
            temp = temp.next;
        }
        System.out.println();
    }
    public static void main(String[] args) {
        Node a = new Node(4);
        Node b = new Node(5);
        Node c = new Node(6);
        Node d = new Node(24);
        Node e = new Node(13);

        a.next = b;     // a.prev = null

        b.prev = a;
        b.next = c;

        c.prev = b;
        c.next = d;

        d.prev = c;
        d.next = e;

        e.prev = d;     // e.next = null

//        displayAll(a);
//        displayRev(e);
        displayByTail(c);    // You can choose random element

    }
}
