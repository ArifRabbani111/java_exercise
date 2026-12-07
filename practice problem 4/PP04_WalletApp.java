public class PP04_WalletApp {
    static class Wallet {
        private static int idCounter = 1;
        private final int id;
        private double balance;
        private String lastWithdrawMode = "NONE";

        public Wallet() {
            this.id = idCounter++;
            this.balance = 0;
        }
        public Wallet(double initialBalance) {
            this.id = idCounter++;
            this.balance = initialBalance;
        }

        public int getId() { return id; }
        public double getBalance() { return balance; }
        public String getLastWithdrawMode() { return lastWithdrawMode; }

        public void deposit(double amount) {
            if (amount > 0) {
                this.balance += amount;
                System.out.println("Deposited $" + amount + " to Wallet#" + id + ". Balance: " + this.balance);
            }
        }

        public void withdraw(double amount) {
            withdraw(amount, "NORMAL");
        }

        public void withdraw(double amount, String mode) {
            if (amount > 0 && amount <= this.balance) {
                this.balance -= amount;
                this.lastWithdrawMode = mode;
                System.out.println("Withdrew $" + amount + " (" + mode + ") from Wallet#" + id +
                        ". Balance: " + this.balance);
            } else {
                System.out.println("Withdraw failed for Wallet#" + id + " (insufficient or invalid amount).");
            }
        }

        // static utility: addBonus takes a reference
        public static void addBonus(Wallet w, double amount) {
            if (w != null && amount > 0) {
                w.balance += amount;
                System.out.println("Bonus $" + amount + " added to Wallet#" + w.id + ". Balance: " + w.balance);
            }
        }

        // static swap method (references)
        public static void swap(Wallet a, Wallet b) {
            Wallet temp = a;
            a = b;
            b = temp;
            System.out.println("Inside swap(): local references swapped (no effect outside).");
        }
    }

    public static void main(String[] args) {
        System.out.println("--- Task#01: Procedural ---");
        double balance_1 = 500, balance_2 = 1000;
        balance_1 = depositProc(balance_1, 200);
        balance_2 = withdrawProc(balance_2, 300);
        System.out.println("Wallet 1: " + balance_1 + ", Wallet 2: " + balance_2);

        System.out.println("\n--- Task#02-#04: Wallet Class ---");
        Wallet w1 = new Wallet();
        Wallet w2 = new Wallet(750);

        w1.deposit(500);
        w1.withdraw(100);
        w1.withdraw(200, "ATM");
        w2.deposit(250);
        w2.withdraw(50, "ONLINE");

        System.out.println("w1 last mode: " + w1.getLastWithdrawMode());
        System.out.println("w2 last mode: " + w2.getLastWithdrawMode());

        System.out.println("\n--- Task#05: addBonus & swap ---");
        Wallet.addBonus(w1, 100);
        Wallet.addBonus(w2, 50);

        System.out.println("Before swap: w1 id=" + w1.getId() + ", w2 id=" + w2.getId());
        Wallet.swap(w1, w2);
        System.out.println("After swap (main): w1 id=" + w1.getId() + ", w2 id=" + w2.getId());
        System.out.println("Note: Java is pass-by-value for references; swap() cannot change caller's variables.");
    }

    static double depositProc(double balance, double amount) { return balance + amount; }
    static double withdrawProc(double balance, double amount) { return balance - amount; }
}