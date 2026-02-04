package Assignemen_5;
// Program to demonstrate thread priorities
class PriorityThread extends Thread {
    public void run() {    // Print thread name and its priority
        for (int i = 1; i <= 3; i++) {
            System.out.println(getName() + " (Priority: " + getPriority() + ") - Count: " + i);
        }
    }
}

public class ThreadPriorityDemo {
    public static void main(String[] args) {
        PriorityThread t1 = new PriorityThread();       // Create three threads
        PriorityThread t2 = new PriorityThread();
        PriorityThread t3 = new PriorityThread();

        t1.setName("Low Priority Thread");           // Set thread names
        t2.setName("Medium Priority Thread");
        t3.setName("High Priority Thread");

        t1.setPriority(Thread.MIN_PRIORITY);  // 1        // Assign different priorities
        t2.setPriority(Thread.NORM_PRIORITY); // 5
        t3.setPriority(Thread.MAX_PRIORITY);  // 10

        t1.start();        // Start threads
        t2.start();
        t3.start();
    }
}
