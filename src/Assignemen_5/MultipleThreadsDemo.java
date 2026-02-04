package Assignemen_5;

/** Java program demonstrating the creation of multiple threads by extending the Thread class. */
public class MultipleThreadsDemo {
    /** Custom Thread class that inherits from java.lang.Thread */
    static class MyThread extends Thread {
        private final int threadNumber;
        public MyThread(int number) {// Constructor to set a unique number and name for the thread
            this.threadNumber = number;
            this.setName("WorkerThread-" + number);
        }
        @Override
        public void run() {
            for (int i = 0; i < 5; i++) { // A simple task: looping and printing the current thread's name
                System.out.println(
                        "[" + currentThread().getName() + "] Task step: " + (i + 1)
                );
                try {  // Pause the thread briefly to allow other threads to run, illustrating concurrent execution.
                    Thread.sleep(10);
                } catch (InterruptedException e) { // This happens if another thread interrupts the current thread
                    currentThread().interrupt();
                    System.err.println(currentThread().getName() + " was interrupted.");
                }
            }
            System.out.println(currentThread().getName() + " has finished its execution.");
        }
    }

    public static void main(String[] args) {
        System.out.println("Main Thread: Starting the application.");
        System.out.println("Main Thread ID: " + Thread.currentThread().getId());

        // --- 1. Create multiple thread objects ---
        MyThread thread1 = new MyThread(1);
        MyThread thread2 = new MyThread(2);
        MyThread thread3 = new MyThread(3);

        // --- 2. Start the threads ---
        // Calling start() allocates system resources and calls the run() method.
        // The threads will now execute concurrently with each other and the main thread.
        thread1.start(); // Starts WorkerThread-1
        thread2.start(); // Starts WorkerThread-2
        thread3.start(); // Starts WorkerThread-3

        // The main thread continues its execution concurrently
        System.out.println("Main Thread: All worker threads have been launched.");
    }
}