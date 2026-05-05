class BankAccount {
    private int balance = 1000;

    public void deposit(int amount) {
        balance += amount;
        System.out.println("Deposited " + amount + ", Balance: " + balance);
    }

    public void withdraw(int amount) {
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

public class BankSimulation1 {
    public static void main(String[] args) {
        BankAccount account = new BankAccount();
        Thread[] customers = new Thread[3];

        // 3 хэрэглэгч үүсгэх
        customers[0] = new Thread(new Customer(account, "deposit", 500));
        customers[1] = new Thread(new Customer(account, "withdraw", 700));
        customers[2] = new Thread(new Customer(account, "withdraw", 600));

        // Урсгалуудыг эхлүүлэх
        for (Thread t : customers) {
            t.start();
        }

        // Хэсэг 1-ийн дагуу энд join() ашиглахгүй тул 
        // үндсэн thread балансыг гүйлгээ дуусахаас өмнө хэвлэх магадлалтай.
        System.out.println("Current Main Balance: " + account.getBalance());
    }
}