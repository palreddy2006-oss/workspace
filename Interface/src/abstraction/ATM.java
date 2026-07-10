
package abstraction;

public interface ATM {
	abstract public void withDrawl(int amount);
	abstract public void deposit(int amount);
	abstract public int checkBalance();

}
