package pattern_problems_using_Stars;

import java.util.Scanner;

public class Pattern19 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter any number");
		int row = sc.nextInt();

		int star = -1;
		int space = row;
		for (int i = 1; i <= row; i++) {
				space--;
				star+=2;
			for (int j = 1; j <= space; j++) {
				System.out.print("  ");

			}
			for (int j = 1; j <= star; j++) {
				System.out.print("* ");
				
			}
			System.out.println();

		}
		
	}
}