package abstraction;

public class Bank {
	private class HDFC implements ATM {
		int balance;

		public void withDrawl(int amount) {
			if (amount <= balance) {
				balance = balance - amount;
				System.out.println("Successfull Tranction");
			} else {
				System.out.println("invalid funds");
			}

		}

		public void deposit(int amount) {
			balance = balance + amount;
		}

		public int checkBalance() {
			return balance;
		}

	}
	public ATM atm() {
		HDFC h = new HDFC();
		return h;
	}
}
