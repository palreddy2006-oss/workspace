package number_problems;

public class Sum_Of_Number_In_Digit {
	public static void main(String[] args) {
	int number = 10000;
	int sum = 0;
	while(number != 0) {
		int LastDigit = number % 10;
		sum = sum+LastDigit;
		number = number / 10;
		
	}
	System.out.println(sum);

}
}