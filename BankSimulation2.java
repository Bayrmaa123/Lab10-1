class BankAccount2 {
    private int balance = 1000;
    public synchronized void deposit(int amount) { // synchronized нэмсэн
        balance += amount;
        System.out.println("Deposited " + amount + ", Balance: " + balance);
    }
    public synchronized void withdraw(int amount) { // synchronized нэмсэн
        if (balance >= amount) {
            balance -= amount;
            System.out.println("Withdrawn " + amount + ", Balance: " + balance);
        }
    }
    public int getBalance() { return balance; }
}

// Customer2 класс нь BankAccount2-ыг ашиглахаар өөрчлөгдөнө
class Customer2 implements Runnable {
    private BankAccount2 account;
    private String action;
    private int amount;
    public Customer2(BankAccount2 account, String action, int amount) {
        this.account = account; this.action = action; this.amount = amount;
    }
    public void run() {
        if (action.equals("deposit")) account.deposit(amount);
        else if (action.equals("withdraw")) account.withdraw(amount);
    }
}

public class BankSimulation2 {
    public static void main(String[] args) throws InterruptedException {
        BankAccount2 account = new BankAccount2();
        Thread[] customers = new Thread[3];
        customers[0] = new Thread(new Customer2(account, "deposit", 500));
        customers[1] = new Thread(new Customer2(account, "withdraw", 700));
        customers[2] = new Thread(new Customer2(account, "withdraw", 600));
        for (Thread t : customers) t.start();
        for (Thread t : customers) t.join(); // Бүх урсгалыг хүлээх
        System.out.println("Final Balance (Safe): " + account.getBalance());
    }
}