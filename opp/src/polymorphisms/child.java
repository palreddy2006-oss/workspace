package polymorphisms;

public class child extends MeathodOverriding  {
	public void btech() {
		System.out.println("CSE");
	}
	public static void main(String[] args) {
		MeathodOverriding p  = new child();
		p.btech();
	}

	
}
