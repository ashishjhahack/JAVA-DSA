package LinkedList;

public class Problem3 {
    public static Node removeNthNode(Node head, int n){
        Node slow = head;
        Node fast = head;
        for (int i = 1; i<= n; i++){
            fast = fast.next;
        }
        if (fast == null){
            head = head.next;
            return head;
        }
        while (fast.next != null){
            slow = slow.next;
            fast = fast.next;
        }
        slow.next = slow.next.next;
        return slow;
    }

    public static Node IntersectionOFTwoList(Node head1, Node head2){
        Node temp1 = head1;
        Node temp2 = head2;          // intialize the head with temp


        // count the length of temp1 & temp2
        int length1 = 0;
        while (temp1 != null){
            length1++;
            temp1 = temp1.next;
        }
        int length2 = 0;
        while (temp2 != null){
            length2++;
            temp2 = temp2.next;
        }

        temp1 = head1;   // Remember, temp1 & temp2 is now b/m null
        temp2 = head2;   // So, you again have to put this head


        // move one node some steps forward and make it equal to the node2
        if (length1 > length2){
            int steps = length1-length2;
            for (int i = 1; i<= steps; i++){
                temp1 = temp1.next;
            }
        }
        else {
            int steps = length2-length1;
            for (int i = 1; i<= steps; i++){
                temp2 = temp2.next;
            }
        }
        while (temp1 != temp2){
            temp1 = temp1.next;
            temp2 = temp2.next;
        }
        return temp1;         // You can also return temp2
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

        Node a2 = new Node(43);
        Node b2 = new Node(14);
//        Node c2 = new Node(5);

        a2.next = b2;
        b2.next = d;



//        displayLL(a);
//        a = removeNthNode(a, 6);
//        displayLL(a);

        Node q = IntersectionOFTwoList(a, a2);
        System.out.println(q.data);
    }
}
