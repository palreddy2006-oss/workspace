package number_problems;
import java.util.Scanner;
public class Armstrong_number {
	public static void main(String[] args) {
		Scanner sc =new Scanner(System.in);
		System.out.println("enter any number");
		int number = sc.nextInt();
		int originalNumber = number;
		int originalNumber2  = number;
		int count = 0;
		
		int result = 0 ;
		int lastDigit = 0;
			while(number != 0) {
			number = number / 10;
			count++;
			}
			while(originalNumber != 0) {
			lastDigit = originalNumber % 10;
			int pow = 1;
			for(int i = 1 ;i <= count ; i++) {
				pow = pow * lastDigit;
				result = result + pow;
			}
			
			originalNumber = originalNumber / 10;
			}
			System.out.println("result");
		if(originalNumber2 == result) {
			System.out.println("Armstrong");
		}else {
			System.out.println("not");
		}
	}

}
