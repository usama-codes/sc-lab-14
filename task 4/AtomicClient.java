
import java.util.Random;

class AtomicClient implements Runnable {
    private final AtomicBankAccount account;
    private final Random random = new Random();

    AtomicClient(AtomicBankAccount account) {
        this.account = account;
    }

    @Override
    public void run() {
        for (int i = 0; i < 5; i++) {
            int amount = random.nextInt(100) + 1;

            if (random.nextBoolean()) {
                account.deposit(amount);
            } else {
                account.withdraw(amount);
            }

            try {
                Thread.sleep(100);
            } catch (InterruptedException ignored) {}
        }
    }
}
