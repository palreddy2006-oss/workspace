package methodprogrmas;

public class Assignment_2 {
	public static int Sum(int number) {
		int lastDigit = 0; 
		int sum = 0;
		while(number != 0 ) {
			lastDigit = number % 10;
			
			sum = sum + lastDigit;
			number  = number / 10;
		}
		return sum;
	}
	public static int Product(int number1) {
		int lastDigit = 0;
		int product = 1;
		while(number1 != 0) {
			lastDigit = number1 % 10;
			
			product = product * lastDigit;
			number1 = number1 / 10;
			
		}
		return product;
	}
	public static boolean Equal(int v) {
		int v1 = Sum(v);
		int v2 = Product(v);
		if( v1 == v2) {
			
			return true;
		}
		else {
			

			return false;
		}

	
	}
	public static void main(String[] args) {
		boolean equal1 = Equal(1243);
		System.out.println(equal1);
	}

}
