package LinkedList;

public class Problem1 {
    public static class Node{
        int data;  // value
        Node next;   // address of the next Node

        // Constructor
        Node(int data){
            this.data = data;
        }
    }

    public static void display(Node head){
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
    }
    public static void deleteNode(Node node){
        node.data = node.next.data;
        node.next = node.next.next;
    }
    public static void main(String[] args) {
        Node a = new Node(5);
        Node b = new Node(3);
        Node c = new Node(9);
        Node d = new Node(8);
        Node e = new Node(16);

        a.next = b;
        b.next = c;
        c.next = d;
        d.next = e;

        display(a);
        System.out.println();

        deleteNode(c);
//        deleteNode(e);       // It shows error b/c null have no value
        display(a);
    }
}
