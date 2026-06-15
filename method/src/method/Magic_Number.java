package method;

public class Magic_Number {
	public static boolean adding(int number) {
		while (number >= 9) {
			int sum = 0;
			if (number != 0) {
				int lastDigit = number % 10;

				sum = sum + lastDigit;
				number = number / 10;
			}
			number = sum;
		}
		return number == 1;
	}

	public static void main(String[] args) {
		boolean v1 = adding(1729);
		System.out.println(v1);
	}

}
