package Assignemen_5;

// Creating multiple threads using Runnable interface
class MyRunnable implements Runnable {
    public void run() {
        // Display thread execution
        for (int i = 1; i <= 5; i++) {
            System.out.println(Thread.currentThread().getName() + " - Count: " + i);
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                System.out.println(e);
            }
        }
    }
}

public class MultipleThreadsUsingInterface {
    public static void main(String[] args) {
        // Create a single runnable object
        MyRunnable obj = new MyRunnable();

        // Create thread objects and assign names
        Thread t1 = new Thread(obj, "Thread A");
        Thread t2 = new Thread(obj, "Thread B");

        // Start threads
        t1.start();
        t2.start();
    }
}
