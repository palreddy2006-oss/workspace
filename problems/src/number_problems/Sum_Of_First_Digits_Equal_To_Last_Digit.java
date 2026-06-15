package number_problems;

import java.util.Scanner;

public class Sum_Of_First_Digits_Equal_To_Last_Digit {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter any number");
		int Digits = 0;
		int sum = 0;
		int number = sc.nextInt();
		int LastNumber = number % 10;
		int FirstDigit = number / 10;
		//System.out.println(number);
		while (FirstDigit != 0) {
			Digits = FirstDigit % 10;
			FirstDigit = FirstDigit/10;
			sum = sum + Digits;
		}
		//System.out.println(sum);
		if(sum == LastNumber) {
			System.out.println("Equal");
		}else {
			System.out.println("Not Equal");
		}
		sc.close();
	}

}
