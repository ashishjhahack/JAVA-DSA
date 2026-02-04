package LinkedList;

public class Problem5 {
    public static Node findMidElement(Node head){
            Node slow = head;
            Node fast = head;

            while (fast.next != null && fast.next.next != null){
                fast = fast.next.next;
                slow = slow.next;
            }
            return slow;
        }
    public static class Node{
            int data;
            Node next;
            Node(int data){
                this.data = data;
            }
        }
    public static void main(String[] args) {
        Node a = new Node(100);
        Node b = new Node(13);
        Node c = new Node(4);
        Node d = new Node(5);
        Node e = new Node(12);
        Node f = new Node(10);
        a.next = b;
        b.next = c;
        c.next = d;
        d.next = e;
        e.next = f;
        // 100 13 4 5 12 10
        Node q = findMidElement(a);
        System.out.println(q.data);

    }

}
