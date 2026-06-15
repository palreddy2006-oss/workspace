package number_problems;

public class Count_Number_Of_Digit {
	public static void main(String[] args) {
		int number = 6543;
		int count = 0;
		while(number != 0) {
			number = number / 10;
			count++;
		}
		System.out.println(count);
	}

}
