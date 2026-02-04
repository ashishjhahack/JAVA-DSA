package LinkedList;

public class Problem8 {
    public static Node findFirstNodeOFCyclicLL(Node head){
        Node fast = head;
        Node slow = head;
        while (fast != null){
            slow = slow.next;
            fast = fast.next.next;
            if (fast == slow) break;
        }
        Node temp = head;
        while (slow != temp){
            temp = temp.next;
            slow = slow.next;
        }
        return temp;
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

        Node q = findFirstNodeOFCyclicLL(a);
    System.out.println("The first element of the Node where the cycle begin is:  "+q.data);
    }
}
