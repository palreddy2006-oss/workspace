package abstraction;

public class customer {
	public static void main(String[] args) {
		Bank b = new Bank();
		ATM card = b.atm();
		card.deposit(1000);
		card.withDrawl(500);
		System.out.println(card.checkBalance());
	}
}
