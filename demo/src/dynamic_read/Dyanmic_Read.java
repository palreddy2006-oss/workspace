package dynamic_read;
import java.util.Scanner;
public class Dyanmic_Read {
	public static void main(String[] args) {
	Scanner scan = new Scanner(System.in);
	System.out.println("Enter your name");
	String name = scan.nextLine();
	System.out.println("Enter your age");
	int age = scan.nextInt();
	System.out.println("Enter your number");
	long number = scan.nextLong();
	System.out.println("Enter your email");
	String email = scan.next();
	System.out.println("name"+name);
	System.out.println("age"+age);
	System.out.println("number"+number);
	System.out.println("email"+email);

}
}