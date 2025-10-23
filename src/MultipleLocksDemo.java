import java.util.ArrayList;
import java.util.List;

class BankAccount {
	int accountNumber;
	double balance;
	
	public BankAccount(int accountNumber, double balance) {
		this.accountNumber = accountNumber;
		this.balance = balance;
	}
}

class BankTransactionDemo {
	List<BankAccount> accounts = new ArrayList<BankAccount>();
}


public class MultipleLocksDemo {
	
}
