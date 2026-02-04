package LinkedList;

public class  Problem7 {

    public static boolean CyclicLL(Node head){
        if (head == null) return false;
        if (head.next == null) return false;
        Node fast = head;
        Node slow = head;
        while (fast != null){
//            if (slow == null) return false;     // for passing test case you have to print this in Leetcode
            slow = slow.next;
//            if (fast.next = null) return false;
            fast = fast.next.next;
            if (fast == slow) return true;
        }
        return false;
    }
    public static void displayLL(Node head){
        Node temp = head;
        while (temp != null){
            System.out.print(temp.data+" ");
            temp = temp.next;
        }
        System.out.println();
    }
    public static class Node{
        int data;
        Node next;
        Node(int data){
            this.data = data;
        }
    }
    public static void main(String[] args) {
        Node a = new Node(3);
        Node b = new Node(2);
        Node c = new Node(0);
        Node d = new Node(-4);

        a.next = b;
        b.next = c;
        c.next = d;
        d.next = b;

        System.out.println(CyclicLL(a));
    }
}
