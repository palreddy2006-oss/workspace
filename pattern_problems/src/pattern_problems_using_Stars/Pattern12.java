package pattern_problems_using_Stars;

import java.util.Scanner;

public class Pattern12 {
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("enter any number for rows");
		int row = sc.nextInt();
		int star = -1;
		int space = (row/2)+1;

		for (int i = 1; i <= row; i++) {
			if(i <= (row/2)+1) {
				space--;
				star += 2;
			}else {
				space++;
				star -= 2;
			}
			for (int j = 1; j <= space; j++) {
				System.out.print("  ");
			}
			for (int k = 1; k <= star; k++) {
				System.out.print("* ");
			}
			System.out.println();

		}

	}

}
