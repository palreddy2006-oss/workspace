package Problems_Loops;

import java.util.Scanner;

public class Odd_Numbers {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter any number");
		int Number = sc.nextInt();
		int n=0;
		if(Number  != 0) {
			for (Number = Number; Number <= 100;Number++) {
				 n = Number % 2;
					if( n != 0) {
						System.out.println(Number);
				}
			}
		}else {
			System.out.println("odd number");
		}
		
	}

}
