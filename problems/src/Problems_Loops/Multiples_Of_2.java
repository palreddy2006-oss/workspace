package Problems_Loops;
import java.util.Scanner;
public class Multiples_Of_2 {
	public static void main(String[] args) {
	System.out.println("Enter a number");
	Scanner sc = new Scanner(System.in);
	int number = sc.nextInt();
	if(number % 2 == 0) {
		for(int i = number; i<=100; i++) {
			int n = i % 2;
			if(n == 0) {
				System.out.println(i);
			}
		}
	}
		
}}
