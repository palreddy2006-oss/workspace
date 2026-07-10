package recursion;

public class Sum_Of_Digit {
	public static int sumOfDigit(int n) {
		if(n == 0) {
			return 0;
		}
		int r = n % 10;
		n = n / 10;
		return r + sumOfDigit(n);
	}
	public static void main(String[] args) {
		System.out.println(sumOfDigit(12));
	}

}

