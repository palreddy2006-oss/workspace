package number_pattern_problems;

import java.util.Scanner;

public class Num_pattern_1 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter any number");
		int row = sc.nextInt();
		int space = row;
		int num = 0;
		for (int i = 1; i <= row; i++) {
			space--;
			num++;
			for (int j = 1; j <= space; j++) {
				System.out.print(" ");
			}
			for (int k = 1; k <=  num; k++) {
				System.out.print(" "+k);
			}
			System.out.println();
		}

	}
}