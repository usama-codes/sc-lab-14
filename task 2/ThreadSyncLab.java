class Counter {
    private int count = 0;

    // synchronized method to prevent race condition
    public synchronized void increment() {
        count++;
    }

    public int getCount() {
        return count;
    }
}

class CounterThread extends Thread {
    private Counter counter;

    public CounterThread(Counter counter) {
        this.counter = counter;
    }

    @Override
    public void run() {
        for (int i = 0; i < 100; i++) {
            counter.increment();
        }
    }
}

public class ThreadSyncLab {
    public static void main(String[] args) {
        Counter sharedCounter = new Counter();

        Thread t1 = new CounterThread(sharedCounter);
        Thread t2 = new CounterThread(sharedCounter);
        Thread t3 = new CounterThread(sharedCounter);

        t1.start();
        t2.start();
        t3.start();

        try {
            // wait for all threads to finish
            t1.join();
            t2.join();
            t3.join();
        } catch (InterruptedException e) {
            System.out.println(e);
        }

        System.out.println("Final Counter Value: " + sharedCounter.getCount());
    }
}
