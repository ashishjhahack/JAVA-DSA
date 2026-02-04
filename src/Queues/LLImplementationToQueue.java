package Queues;

public class LLImplementationToQueue {
    public static class QueueLL{
        Node head = null;
        Node tail = null;
        int size = 0;
        void add(int x){
            Node temp = new Node(x);
            if (size == 0){
                head = tail = temp;
            }
            else {
                tail.next = temp;
                tail = temp;
            }
            size++;
        }
        int peek(){
            if (size == 0){
                System.out.println("Q is Empty");
                return -1;
            }
            return head.val;
        }
        int remove(){
            if (size == 0){
                System.out.println("Q is Empty");
                return -1;
            }
            head = head.next;
            size--;
            return head.val;
        }
        void display(){
            if (size == 0){
                System.out.println("Q is Empty");
            }
            Node temp = head;
            while (temp != null){
                System.out.print(temp.val+ " ");
                temp = temp.next;
            }
            System.out.println();
        }
    }
    public static class Node{
        int val;
        Node next;
        Node(int val){
            this.val = val;
        }
    }
    public static void main(String[] args) {
        QueueLL q = new QueueLL();
        q.add(1);
        q.add(2);
        q.add(3);
        q.add(4);
        q.add(5);
        q.display();
        System.out.println(q.peek());
        q.remove();
        q.display();
        System.out.println(q.size);
    }
}
