import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

// 1. Банкны дансны класс (Синхрончлогдсон)
class BankAccount {
    private int balance = 1000;

    public synchronized void deposit(int amount) {
        balance += amount;
        System.out.println("Deposited " + amount + ", Balance: " + balance);
    }

    public synchronized void withdraw(int amount) {
        if (balance >= amount) {
            balance -= amount;
            System.out.println("Withdrawn " + amount + ", Balance: " + balance);
        } else {
            System.out.println("Insufficient funds for " + amount);
        }
    }

    public int getBalance() {
        return balance;
    }
}

// 2. Хэрэглэгчийн класс (Runnable)
class Customer implements Runnable {
    private BankAccount account;
    private String action;
    private int amount;

    public Customer(BankAccount account, String action, int amount) {
        this.account = account;
        this.action = action;
        this.amount = amount;
    }

    @Override
    public void run() {
        if (action.equals("deposit")) {
            account.deposit(amount);
        } else if (action.equals("withdraw")) {
            account.withdraw(amount);
        }
    }
}

// 3. Үндсэн симуляци класс
public class BankSimulation3 {
    public static void main(String[] args) throws InterruptedException {
        BankAccount account = new BankAccount();

        // 2 thread-тэй ExecutorService (thread pool) үүсгэх
        ExecutorService executor = Executors.newFixedThreadPool(2);

        // Даалгавруудыг executor руу илгээх
        executor.submit(new Customer(account, "deposit", 500));
        executor.submit(new Customer(account, "withdraw", 700));
        executor.submit(new Customer(account, "withdraw", 600));

        // Executor-ийг хаах (шинээр ажил авахгүй)
        executor.shutdown();

        // Бүх ажил дуусахыг хүлээх
        while (!executor.isTerminated()) {
            Thread.sleep(100); // 100ms тутамд шалгах
        }

        // Эцсийн үр дүнг хэвлэх (Хүлээгдэж буй утга: 200)
        System.out.println("Final Balance: " + account.getBalance());
    }
}