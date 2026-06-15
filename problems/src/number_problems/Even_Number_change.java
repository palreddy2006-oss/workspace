package number_problems;

import java.util.Scanner;

public class Even_Number_change {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number");
		int number = sc.nextInt();
		int count = 0;
		int Remaining = 0;
		int LastDigits = 0;
		int reinitialized = 0;
		int Reverse = 0;
		int Originalnumber = number;
		while (number != 0) {
			number = number / 10;
			count++;
		}

		int Multiple = count / 2;

		int Multiple2 = (int) (Math.pow(10, Multiple));

		LastDigits = Originalnumber % (Multiple2);

		reinitialized = (LastDigits * (Multiple2));
		Remaining = Originalnumber / Multiple2;
		Reverse = reinitialized + Remaining;

		System.out.println("FinalOutput-->" + Reverse);

	}
}
