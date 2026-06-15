package number_problems;

public class Reverse_Number {
	public static void main(String[] args) {
		int number = 123;
		int LastDigit = 0;
		int reversenumber = 0;
		int remianing = 0;
		for(int i = 0;i <= 100;i++) {
			LastDigit = number % 10;
			reversenumber = (reversenumber*10)+LastDigit;
			remianing = number / 10;
			number = remianing;
			if(remianing == 0) {
			break;
			}
		}System.out.println(reversenumber);
		System.out.println(LastDigit);
	}

}
