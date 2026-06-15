package pattern_problems_using_Stars;

import java.util.Scanner;

public class Pattern16 {
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("enter row");
		
		
		int row = sc.nextInt();
		int star = 0;
		int space = 0;
		int star2 = -1;
		for (int i = 1; i <= row; i++) {
			
			if (i <= 2) {
				 star++;
				 space = 0;
				star2++;
			} else if(i <= row-1){
				star = 1;
				space++;
				star2 = 1;
			}else {
				star = row;
				star2 = 0;
			}
			for (int j = 1; j <= star; j++) {
				
				System.out.print("* ");
				
			}
			for (int k = 1; k <= space; k++) {
				System.out.print("  ");
			}
			for (int l = 1; l <= star2; l++) {
				if( i == 2 && l >= star2) {
					continue;
				}
				System.out.print("* ");
			}
			System.out.println();
		}

	}
}

