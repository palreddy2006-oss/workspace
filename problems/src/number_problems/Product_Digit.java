package number_problems;

public class Product_Digit {
	public static void main(String[] args) {
	int number = 32;
	int product = 1;
	while(number != 0) {
		int LastDigit = number % 10;
		product = product*LastDigit;
		number = number / 10;
		
	}
	System.out.println(product);

}
}