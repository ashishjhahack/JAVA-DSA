package LinkedList.DoublyLL;

public class DLL_mtd {
    public static class Node{
        int val;
        Node next;
        Node prev;
        Node(int val){
            this.val = val;
        }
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
    public static Node insertionAtHead(Node head, int val){
        Node t = new Node(9);
        t.next = head;
        head.prev = t;
        head = t;
        return head;
    }
    public static void insertionAtTail(Node head, int val){
        Node temp = head;
        // temp ko tail tk leke jate h
        while (temp.next != null){
            temp = temp.next;
        }
        Node t = new Node(val);
        temp.next = t;
        t.prev = temp;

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

        displayByTail(a);
        Node newHead = insertionAtHead(a,9);
        displayByTail(newHead);

        insertionAtTail(a, 45);
        displayByTail(a);
    }
}
