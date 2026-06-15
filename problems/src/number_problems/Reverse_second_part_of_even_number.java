package number_problems;
import java.util.Scanner;
public class Reverse_second_part_of_even_number {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter any number");
		int number = sc.nextInt();
		int OriginalNumber = number;
		int count = 0;
		int result = 0;
		int Remaining = 0;
		int SecondPart = 0;
		int result2 = 0;
		while(number != 0) {
			number = number / 10;
			count++;
		}System.out.println(count);
		int m = count/2;
		int powers =(int) Math.pow(10, m);
		SecondPart = OriginalNumber % powers;
		Remaining = OriginalNumber / powers;
		
		for (int i = 0 ;i <= 100; i++) {
		while(SecondPart != 0 ) {
			 int LastDigit = SecondPart % 10;
			 result = (result * 10) + LastDigit;
			 SecondPart = SecondPart/10;
					 
		}
	}
		result2 = (Remaining * powers) + result;
		System.out.println(result2);
		sc.close();

}}
