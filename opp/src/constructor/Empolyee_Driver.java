package constructor;

public class Empolyee_Driver {
	public static void main(String[] args) {
		Empolyee e1 = new Empolyee(1,"abhi","abhi@1234");
		e1.display();
		Empolyee e2 = new Empolyee(1,"abh","abhi@12");
		e2.display();
		e2.display(123456);
		
		
	}
}
