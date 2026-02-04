package LinkedList;

public class Implimentation2 {

    public static class Node{
        int data;
        Node next;
        Node(int data){
            this.data = data;
        }
    }
    public static void displayLL(Node head){
        Node temp = head;
        while (temp != null){
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
        System.out.println();
    }
    // This is the second insertAtEnd mtd
    public static void insertAtEnd(Node head, int val){
        Node temp = new Node(val);
        Node t = head;
        while (t.next != null){
            t = t.next;
        }
        t.next = temp;
    }
    public static void main(String[] args) {
        Node a = new Node(5);
        insertAtEnd(a, 4);
        displayLL(a);
    }
}
