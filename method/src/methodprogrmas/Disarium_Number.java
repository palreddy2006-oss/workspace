package methodprogrmas;

public class Disarium_Number {
	public static int count(int number) {
		int Digit = 0;
		while (number != 0) {
			number = number / 10;
			Digit++;
		}
		return Digit;
	}

	public static int  power(int number, int number2) {
		int result2 = 0;
		
		while (number != 0) {
			int lastDigit = number % 10;
			int m = lastDigit;
			int result = 1;
			for (int i = 1; i <= number2; i++) {
				result = m * result;
			}
			number2--;
			number = number / 10;
			result2 = result + result2;
		}
		
		
		System.out.println(result2);

		return result2;
	}
	public static boolean disarium(int number) {
		int v1 = count(number);
		int v2 = power(number,v1);
		return number==v2;
	}public static void main(String[] args) {
		boolean v3 = disarium(519);
		System.out.println(v3);
	}

}
