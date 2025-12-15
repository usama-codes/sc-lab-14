import java.util.concurrent.CopyOnWriteArrayList;

class ListWorker implements Runnable {
    private final CopyOnWriteArrayList<Integer> list;
    private final int threadId;

    ListWorker(CopyOnWriteArrayList<Integer> list, int threadId) {
        this.list = list;
        this.threadId = threadId;
    }

    @Override
    public void run() {
        // Write
        for (int i = 0; i < 5; i++) {
            list.add(threadId * 10 + i);
        }

        // Read
        for (Integer value : list) {
            System.out.println("Thread " + threadId + " reads: " + value);
        }
    }
}

public class CopyOnWriteDemo {
    public static void main(String[] args) throws InterruptedException {
        CopyOnWriteArrayList<Integer> sharedList = new CopyOnWriteArrayList<>();

        Thread t1 = new Thread(new ListWorker(sharedList, 1));
        Thread t2 = new Thread(new ListWorker(sharedList, 2));
        Thread t3 = new Thread(new ListWorker(sharedList, 3));

        t1.start();
        t2.start();
        t3.start();

        t1.join();
        t2.join();
        t3.join();

        System.out.println("Final List: " + sharedList);
    }
}
