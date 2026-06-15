package pattern_problems_using_Stars;

import java.util.Scanner;

public class Pattern8 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter any number for rows");
		char row = sc.next().charAt(0);
		int star = -1;
		int space = row+1;
		
		for(char i = 'A';i <= row;i++) {
			star +=2;
			space--;
			for(char j = 'A' ;j <= space;j++) {
				System.out.print("  ");
			}
			for(char k = 'A'; k<=star;k++) {
				System.out.print(k+" ");
			}
			System.out.println();
		}
	}

}
