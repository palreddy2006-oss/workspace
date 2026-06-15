package number_pattern_problems;

import java.util.Scanner;

public class Num_Pattern_2 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter any number");
		int row = sc.nextInt();
		int space = row;
		int star = 0;
		for (int i = 1; i <= row; i++) {
			space--;
			star++;
			for (int j = 1; j <= space; j++) {
				System.out.print(" ");
			}
			for (int k = 1; k <= star; k++) {
				System.out.print(" "+i);
			}
			System.out.println();
		}

	}
}