public class AtomicBankSimulation {
    public static void main(String[] args) throws InterruptedException {
        AtomicBankAccount account = new AtomicBankAccount(500);

        Thread t1 = new Thread(new AtomicClient(account), "Client-1");
        Thread t2 = new Thread(new AtomicClient(account), "Client-2");
        Thread t3 = new Thread(new AtomicClient(account), "Client-3");

        t1.start();
        t2.start();
        t3.start();

        t1.join();
        t2.join();
        t3.join();

        System.out.println("Final Balance: " + account.getBalance());
    }
}
