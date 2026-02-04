package Assignemen_5;

public class CurrentThreadInfo {

    public static void main(String[] args) {
        Thread currentThread = Thread.currentThread();     // --- 1. Get a reference to the current thread ---

        System.out.println("--- Current Thread Information ---");
        System.out.println("Executing code within: " + currentThread.getName());

        System.out.println("\n[Details of the Thread Object]");    // --- 2. Display key thread properties ---

        System.out.println("ID: " + currentThread.getId());        // Get the unique identifier for this thread

        System.out.println("Name: " + currentThread.getName()); // Get the name of the thread (usually "main" for the entry point)

        // Get the priority (default is usually 5, range 1 to 10)
        System.out.println("Priority: " + currentThread.getPriority());

        // Get the state of the thread (e.g., RUNNABLE)
        System.out.println("State: " + currentThread.getState());

        // Get the thread group it belongs to
        System.out.println("Thread Group: " + currentThread.getThreadGroup().getName());

        // Check if the thread is a daemon thread (background service thread)
        System.out.println("Is Daemon: " + currentThread.isDaemon());

        // The current thread executes line by line. Let's demonstrate.
        System.out.println("\nAnother task executed by: " + Thread.currentThread().getName());
    }
}