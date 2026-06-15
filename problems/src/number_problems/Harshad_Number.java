package number_problems;
import java.util.Scanner;
public class Harshad_Number {
	public static void main(String[] arsgs) {
		Scanner sc= new Scanner(System.in);
System.out.println("enter a number");
		int number =sc.nextInt();
		int originalNumber = number;
		int sum = 0;
		while(number != 0) {
			int LastDigit = number % 10;
			sum = sum+LastDigit;
			number = number / 10;
			
		}
		System.out.println(sum);
		if(originalNumber % sum == 0) {
			System.out.print("it is a harshad number");
		}else {
			System.out.println("not a harshad number");
		}

			sc.close();
	}

}
