package pattern_problems_using_Stars;

import java.util.Scanner;

public class Pattern17 {
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("enter rows");
		
		int r = sc.nextInt();
		System.out.println("enter cols");
		int c = sc.nextInt();
		for (int i = 1; i <= r; i++) {
			for (int j = 1; j <= c; j++) {
				if (i == 1 || j == 1 || i == r || j == c) {
					System.out.print("* ");
				} else {
					System.out.print("  ");
				}
			}
			System.out.println();
		}

	}
}
