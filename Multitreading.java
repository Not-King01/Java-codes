// Class that extends the Thread class
class MyThread extends Thread {
    private String threadName;

    // Constructor to assign a name to the thread
    MyThread(String name) {
        threadName = name;
    }

    // Overriding the run() method
    @Override
    public void run() {
        // Code to be executed by the thread
        for (int i = 1; i <= 5; i++) {
            System.out.println(threadName + " - Count: " + i);
            try {
                // Making the thread sleep for a while
                Thread.sleep(5000); // 500 milliseconds
            } catch (InterruptedException e) {
                System.out.println(threadName + " interrupted.");
            }
        }
        System.out.println(threadName + " finished.");
    }
}

public class Multitreading {
    public static void main(String[] args) {
        // Creating thread objects
        MyThread thread1 = new MyThread("Thread 1");
        MyThread thread2 = new MyThread("Thread 2");

        // Starting the threads
        thread1.start();
        thread2.start();

        // Main thread work
        for (int i = 1; i <= 5; i++) {
            System.out.println("Main Thread - Count: " + i);
            try {
                Thread.sleep(500); // 500 milliseconds
            } catch (InterruptedException e) {
                System.out.println("Main Thread interrupted.");
            }
        }
        System.out.println("Main Thread finished.");
    }
}
