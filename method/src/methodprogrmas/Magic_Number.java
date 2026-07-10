package methodprogrmas;

public class Magic_Number {
	public static boolean adding(int number) {
		while (number > 9) {
			int sum = 0;

			while (number != 0) {
				int lastDigit = number % 10;
				sum = sum + lastDigit;
				number = number / 10;
			}

			number = sum;
		}

		return number == 1;
	}

	public static void main(String[] args) {
		boolean v2 = adding(19);
		System.out.println(v2);
	}
}