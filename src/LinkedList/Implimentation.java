package LinkedList;

public class Implimentation {
    public static class Node{
        int data;
        Node next;
        Node(int data){
            this.data = data;
        }
    }
    public static class linkedlist{
        Node head = null;
        Node tail = null;
        int size = 0;
        void insertAtEnd(int val){
            Node temp = new Node(val);
            if (head == null){     // For empty list
                head = temp;
             //   tail = temp;
            }
            else {               // For non - empty list
                tail.next = temp;
             //   tail = temp;
            }
            tail = temp;     // if and else have statement then we write like this
            size++;
        }
        void display(){
            Node temp = head;
            while (temp != null){
                System.out.print(temp.data + " ");
                temp = temp.next;
            }
            System.out.println();
        }

        // we don't have to use this size() mtd b/c we can easily solve this
//        int size(){
//            Node temp = head;
//            int count = 0;
//            while (temp != null){
//                count++;
//                temp = temp.next;
//            }
//            return count;
//        }
        void insertAtHead(int val){
            Node temp = new Node(val);
            if (head == null){
                head = tail = temp;
            }
            else {
                temp.next = head;
                head = temp;
            }
            size++;
        }
        void insertAt(int idx, int val){
            Node t = new Node(val);
            Node temp = head;
            if (idx == size){
                insertAtEnd(val);
                return;
            }
            else if (idx == 0){       // For printing in 0th index
                insertAtHead(val);
                return;
            }
            else if (idx < 0 || idx > size){
                System.out.println("Please enter valid index");
                return ;
            }
            for (int i = 1; i<=idx-1; i++){
                temp = temp.next;
            }
            t.next = temp.next;   // For connecting the element
            temp.next = t;
            size++;
        }
        int getAt(int idx){
            if (idx < 0 || idx > size){
                System.out.println("Please enter valid index");
                return -1;
            }
            Node temp = head;
            for (int i = 1; i<=idx; i++){
                temp = temp.next;
            }
            return temp.data;
        }
        void deleteAt(int idx){
            if (idx == 0) head = head.next;
            Node temp = head;
            for (int i = 1; i<=idx-1; i++){
                temp = temp.next;
            }
            temp.next = temp.next.next;
            tail = temp;   // Explanation is in the copy.
            size--;
        }
    }
    public static void main(String[] args) {
        linkedlist ll = new linkedlist();
        ll.insertAtEnd(4);   // 4
        ll.insertAtEnd(5);   // 4 5
        ll.display();
        System.out.println(ll.size);

        ll.insertAtHead(123);
        ll.display();

        ll.insertAt(1, 2424);

        ll.insertAt(2, 42423256);
        ll.insertAt(5, 522224245);    // But its not inset this as a tail for this you have to use insertAtEnd mtd
//        ll.insertAtEnd(54);

        ll.insertAt(0, 1);        // For this also use mtd called insertAtHead()

        ll.display();
        System.out.println(ll.tail.data);

        System.out.println(ll.getAt(4));
        System.out.println(ll.getAt(10));

        ll.deleteAt(3);
        ll.deleteAt(0);
        ll.display();
        System.out.println(ll.tail.data);   // This is also print the last remove element as a tail. So, we have to print our new last element as a tail
    }
}
