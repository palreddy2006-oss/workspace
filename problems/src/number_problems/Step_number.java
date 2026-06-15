package number_problems;

import java.util.Scanner;

public class Step_number {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter any number:");
		int number = Math.abs(sc.nextInt());
		boolean isStepNumber = true; 
		int previousDigit = number % 10;
		number = number / 10; 
		while (number > 0) {
			int currentDigit = number % 10;
			if (Math.abs(currentDigit - previousDigit) != 1) {
				isStepNumber = false;
				break;
			}
			previousDigit = currentDigit;
			number = number / 10;
		}
		if (isStepNumber) {
			System.out.println("It is a step number");
		} else {
			System.out.println("NOT a step number");
		}
		sc.close();	
	}
}