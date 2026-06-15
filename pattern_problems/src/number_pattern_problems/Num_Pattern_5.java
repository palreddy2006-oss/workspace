package number_pattern_problems;

import java.util.Scanner;

public class Num_Pattern_5 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter any number");
		int row = sc.nextInt();
		int n2= 01;
		int num = row+1;
		for (int i = 1; i <= row; i++) {
			
			num--;
			
			for (int k = 1; k <=  num; k++) {
				System.out.print( n2+"  ");
				n2++;
			}
			System.out.println();
		}

	}
}