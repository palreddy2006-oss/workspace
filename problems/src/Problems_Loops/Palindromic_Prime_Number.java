package Problems_Loops;

public class Palindromic_Prime_Number {
	public int palindrom(int number) {
		int originalNumber = number;
		int reverseNumber = 0;
		while (number != 0) {
			int lastDigit = number % 10;
			reverseNumber = (reverseNumber * 10) + lastDigit;
			number = number / 10;
		}
		return reverseNumber;

	}

	public void prime(int number) {
		int count = 0;
		while (number > 2) {
			for (int i = 2; i <= number / 2; i++) {
				if (number % i == 0) {
					count++;
					break;
				}
			}

		}
		if (count == 0) {
			System.out.println("prime");
		} else {
			System.out.println("Not a prime");
		}
	}

	public static void main(String[] args) {
		Palindromic_Prime_Number obj = new Palindromic_Prime_Number();

		int v = obj.palindrom(121);
		obj.prime(v);
	}
}
