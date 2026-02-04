package Stack;

public class
LinkedListImplimentationtoStack {
    public static class Node{        // User defined datatype
        int val;
        Node next;
        Node(int val){
            this.val = val;
        }
    }
    public static class LLStack{      // User-Defined data structure
        private Node head = null;
        private int size = 0;
        void push(int x){
            Node temp = new Node(x);
            temp.next = head;
            head = temp;
            size++;
        }
        int pop(){
            if (head == null){
                System.out.println("Stack is Empty");
                return -1;
            }
            int x = head.val;
            head = head.next;
            return x;
        }
        int peek(){
            if (head == null){
                System.out.println("Stack is Empty");
                return -1;
            }
            return head.val;
        }
        void displayRec(Node h){
            if (h == null) return;
            displayRec(h.next);
            System.out.print(h.val+ " ");
        }
        void display(){
            displayRec(head);
            System.out.println();
        }
        void displayRev(){
            Node temp = head;
            while (temp != null){
                System.out.print(temp.val+" ");
                temp = temp.next;
            }
            System.out.println();
        }
        int size(){      // getter
            return size;
        }
        boolean isEmpty(){
            if (size == 0) return true;
            return false;
        }
    }
    public static void main(String[] args) {
        LLStack st = new LLStack();
        st.push(4);
        st.display();
        st.push(5);
        st.display();
        st.push(1);
        st.display();    // 4 5 1
        st.peek();
        System.out.println(st.size());
        st.pop();
        st.display();
        System.out.println(st.isEmpty());
    }
}
