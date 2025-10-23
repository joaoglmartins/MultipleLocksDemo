import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class MultipleLocksDemo {
	static class BankAccount {
		final int accountNumber;
		double balance;
		final Lock lock = new ReentrantLock(); 
		
		public BankAccount(int accountNumber, double balance) {
			this.accountNumber = accountNumber;
			this.balance = balance;
		}
		
		public void deposit(double amount) {
            lock.lock();
            try {
                balance += amount;
            } finally {
                lock.unlock();
            }
        }
		
		public void withdraw(double amount) {
            lock.lock();
            try {
                if (balance >= amount) {
                    balance -= amount;
                }
            } finally {
                lock.unlock();
            }
        }
	}
	
	class BankTransactionDemo {
		static List<BankAccount> accounts = new ArrayList<BankAccount>();
		
		public static void main(String[] args) {
	        for (int i = 1; i <= 3; i++) {
	            accounts.add(new BankAccount(i, 1000.00));
	        }

	        List<Thread> threads = new ArrayList<>();

	        for (int i = 0; i < 3; i++) {
	            threads.add(new Thread(new DepositTask(accounts), "Deposit-Thread-" + (i + 1)));
	            threads.add(new Thread(new WithdrawTask(accounts), "Withdraw-Thread-" + (i + 1)));
	        }

	        threads.forEach(t -> t.start());

	        for (Thread t : threads) {
	            try {
	                t.join();
	            } catch (InterruptedException e) {
	                Thread.currentThread().interrupt();
	            }
	        }
	    }
	}
	
	
	static class DepositTask implements Runnable 
	{
		private final List<BankAccount> accounts;
        private final Random random = new Random();

        public DepositTask(List<BankAccount> accounts) {
            this.accounts = accounts;
        }

        @Override
        public void run() {
            for (int i = 0; i < 5; i++) {
                BankAccount account = accounts.get(random.nextInt(accounts.size()));
                double amount = 100 + random.nextInt(100);
                account.deposit(amount);
            }
        }
	}
	
	static class WithdrawTask implements Runnable 
	{
		private final List<BankAccount> accounts;
        private final Random random = new Random();

        public WithdrawTask(List<BankAccount> accounts) {
            this.accounts = accounts;
        }

        @Override
        public void run() {
            for (int i = 0; i < 5; i++) {
                BankAccount account = accounts.get(random.nextInt(accounts.size()));
                double amount = 50 + random.nextInt(100);
                account.withdraw(amount);
            }
        }
	}
	
}
