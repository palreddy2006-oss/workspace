package number_problems;

public class Revese_number_While {

	public static void main(String[] args) {
		int number =123;
		int result = 0;
		while(number != 0 ) {
			 int LastDigit = number % 10;
			 result = (result * 10) + LastDigit;
			 number = number/10;
					 
		}
		System.out.println(result);
	}
}
