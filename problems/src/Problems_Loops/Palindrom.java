package Problems_Loops;
import java.util.Scanner;
public class Palindrom {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter a number");
		int number = sc.nextInt();
		int originalNumber = number;
		int LastDigit = 0;
		int Remianing = 0;
		int ReverseNumber = 0;
		for (int i = 0; i <= 10; i++) {
			LastDigit = number % 10;
			ReverseNumber = (ReverseNumber*10)+LastDigit;
			Remianing = number / 10;
			number = Remianing;
			if(Remianing == 0) {
			break;
			}
			
			}
				if(originalNumber == ReverseNumber) {
					System.out.println("it is a palindrom");
				}else {
					System.out.println("it is not a palindrom number");
				}
		
	}

}
