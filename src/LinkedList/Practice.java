package LinkedList;

public class Practice {
    public static void displayRecursively(Node head){
        if (head == null) return;
        System.out.print(head.data+" ");
        displayRecursively(head.next);
    }
    public static void displayLL(Node head){
        Node temp = head;
        while (temp != null){
            System.out.print(temp.data+" ");
            temp = temp.next;
        }
        System.out.println();
    }
    public static void displayLLMTD2(Node head){
        Node temp = head;
        for (int i = 0; i<=2; i++){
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
        Node a = new Node(5);
        Node b = new Node(9);
        Node c = new Node(10);

        System.out.println(a.data);
        a.next = b;
        System.out.println(a.next.data);
        b.next = c;
        c.next = null;


        // using while loop
        displayLL(a);

        // using for loop
        displayLLMTD2(a);

        // using RECURSION
        displayRecursively(a);
    }
}
