import java.util.concurrent.atomic.AtomicInteger;

class AtomicBankAccount {
    private final AtomicInteger balance = new AtomicInteger();

    AtomicBankAccount(int initialBalance) {
        balance.set(initialBalance);
    }

    public void deposit(int amount) {
        int newBalance = balance.addAndGet(amount);
        System.out.println(Thread.currentThread().getName()
                + " deposited " + amount + " | Balance: " + newBalance);
    }

    public void withdraw(int amount) {
        while (true) {
            int current = balance.get();
            if (current < amount) {
                System.out.println(Thread.currentThread().getName()
                        + " failed to withdraw " + amount + " | Balance: " + current);
                return;
            }
            if (balance.compareAndSet(current, current - amount)) {
                System.out.println(Thread.currentThread().getName()
                        + " withdrew " + amount + " | Balance: " + (current - amount));
                return;
            }
        }
    }

    public int getBalance() {
        return balance.get();
    }
}
