package pattern_problems_using_Stars;

import java.util.Scanner;

public class Pattern5 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter number of rows");

		int row = sc.nextInt();
		System.out.println("Enter number of col");

		int col = sc.nextInt();
		for (int i = 1; i <= row; i++) {
			for (int j = 1 ; j <= col ; j++){
				if(row == col) {
					if(i == j || i + j == row + 1 || i + j == col + 1) {
						System.out.print("* ");
						
					}else {
						System.out.print("  ");
					}
				}else {
					System.out.println("give correct row and col values");
					break;
				}
			}	
			System.out.println("");
		}
	}
}
